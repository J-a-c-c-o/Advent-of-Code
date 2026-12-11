package nl.jtepoel.AOC.utils;

import java.math.BigInteger;
import java.util.*;

public record Range(BigInteger min, BigInteger max) {

    private static final BigInteger ONE = BigInteger.ONE;

    public static Range all() {
        return new Range(null, null);
    }

    public static Range point(long value) {
        return point(BigInteger.valueOf(value));
    }

    public static Range point(BigInteger value) {
        return new Range(value, value);
    }

    public boolean isEmpty() {
        return min != null && max != null && min.compareTo(max) > 0;
    }

    public boolean contains(BigInteger value) {
        return (min == null || value.compareTo(min) >= 0)
                && (max == null || value.compareTo(max) <= 0);
    }

    public BigInteger size() {
        if (min == null || max == null) {
            throw new IllegalStateException("Infinite range");
        }

        return max.subtract(min).add(ONE);
    }

    public Range intersect(Range other) {
        BigInteger newMin = min == null ? other.min
                : other.min == null ? min
                : min.max(other.min);

        BigInteger newMax = max == null ? other.max
                : other.max == null ? max
                : max.min(other.max);

        Range result = new Range(newMin, newMax);

        return result.isEmpty() ? null : result;
    }

    public boolean overlaps(Range other) {
        return intersect(other) != null;
    }

    public boolean isAdjacent(Range other) {
        return max != null && other.min != null
                && max.add(ONE).equals(other.min)
                || other.max != null && min != null
                && other.max.add(ONE).equals(min);
    }

    public Range merge(Range other) {
        if (!overlaps(other) && !isAdjacent(other)) {
            throw new IllegalArgumentException("Ranges cannot be merged");
        }

        BigInteger newMin = min == null || other.min == null
                ? null : min.min(other.min);

        BigInteger newMax = max == null || other.max == null
                ? null : max.max(other.max);

        return new Range(newMin, newMax);
    }

    public List<Range> reverse(Linear expression) {
        BigInteger a = expression.a();
        BigInteger b = expression.b();

        if (a.signum() == 0) {
            return contains(b) ? List.of(all()) : List.of();
        }

        if (a.signum() < 0) {
            Range transformed = new Range(
                    max == null ? null : max.negate(),
                    min == null ? null : min.negate()
            );

            return transformed.reverse(expression.negate());
        }

        BigInteger newMin = min == null ? null
                : ceilDiv(min.subtract(b), a);

        BigInteger newMax = max == null ? null
                : floorDiv(max.subtract(b), a);

        Range result = new Range(newMin, newMax);

        return result.isEmpty() ? List.of() : List.of(result);
    }

    public static BigInteger floorDiv(BigInteger a, BigInteger b) {
        BigInteger[] result = a.divideAndRemainder(b);

        if (result[1].signum() != 0 && a.signum() < 0) {
            return result[0].subtract(ONE);
        }

        return result[0];
    }

    public static BigInteger ceilDiv(BigInteger a, BigInteger b) {
        return floorDiv(a.negate(), b).negate();
    }

    public static List<Range> mergeAll(List<Range> ranges) {
        ranges.sort((a, b) -> {
            if (a.min == null) return b.min == null ? 0 : -1;
            if (b.min == null) return 1;
            return a.min.compareTo(b.min);
        });

        List<Range> result = new ArrayList<>();

        for (Range range : ranges) {
            if (result.isEmpty()) {
                result.add(range);
                continue;
            }

            Range last = result.getLast();

            if (last.overlaps(range) || last.isAdjacent(range)) {
                result.set(result.size() - 1, last.merge(range));
            } else {
                result.add(range);
            }
        }

        return result;
    }


    public static List<Range> condition(Linear left, Linear right, Operator operator) {
        Linear expression = left.subtract(right);

        BigInteger a = expression.a();
        BigInteger b = expression.b();

        if (expression.isConstant()) {
            int comparison = b.compareTo(BigInteger.ZERO);

            boolean matches = switch (operator) {
                case GT -> comparison > 0;
                case GE -> comparison >= 0;
                case LT -> comparison < 0;
                case LE -> comparison <= 0;
                case EQ -> comparison == 0;
                case NEQ -> comparison != 0;
            };

            return matches ? List.of(all()) : List.of();
        }

        if (a.signum() < 0) {
            a = a.negate();
            b = b.negate();
        }

        BigInteger root = b.negate();

        return switch (operator) {
            case LT -> List.of(new Range(
                    null,
                    floorDiv(root.subtract(ONE), a)
            ));

            case LE -> List.of(new Range(
                    null,
                    floorDiv(root, a)
            ));

            case GT -> List.of(new Range(
                    floorDiv(root, a).add(ONE),
                    null
            ));

            case GE -> List.of(new Range(
                    ceilDiv(root, a),
                    null
            ));

            case EQ -> {
                BigInteger[] result = root.divideAndRemainder(a);

                yield result[1].signum() == 0
                        ? List.of(point(result[0]))
                        : List.of();
            }

            case NEQ -> {
                BigInteger[] result = root.divideAndRemainder(a);

                if (result[1].signum() != 0) {
                    yield List.of(all());
                }

                BigInteger value = result[0];

                yield List.of(
                        new Range(null, value.subtract(ONE)),
                        new Range(value.add(ONE), null)
                );
            }
        };
    }
}
