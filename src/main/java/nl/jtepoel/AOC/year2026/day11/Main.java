package nl.jtepoel.AOC.year2026.day11;


import java.math.BigInteger;
import java.util.List;
import java.util.*;

import nl.jtepoel.AOC.utils.Operator;
import nl.jtepoel.AOC.utils.Range;
import nl.jtepoel.AOC.utils.Linear;
import nl.jtepoel.AOC.utils.Utils;

public class Main {

    Utils utils = new Utils();

    public static void main(String[] args) {
        long start = System.currentTimeMillis();
        Main main = new Main();
        String part1 = main.part1();
        long part1Time = System.currentTimeMillis() - start;
        String part2 = main.part2();
        long part2Time = System.currentTimeMillis() - start - part1Time;

        System.out.println("Part 1: " + part1 + " took " + part1Time + "ms");
        System.out.println("Part 2: " + part2 + " took " + part2Time + "ms");
    }

    public List<String> getInput() {
        return utils.getLines(Utils.LOCSRC + "/year2026/day11/input.txt");
    }

    public String part1() {
        List<String> input = getInput();
        long acc = 2026;

        for (String in : input) {
            String[] split = in.trim().split("\\s+");

            long a = split[2].equals("acc") ? acc : Long.parseLong(split[2]);
            long b = split[4].equals("acc") ? acc : Long.parseLong(split[4]);

            long number = switch (split[3]) {
                case "+" -> a + b;
                case "-" -> a - b;
                default -> throw new IllegalArgumentException("Unknown operator: " + split[3]);
            };

            if (split.length >= 9) {
                String condition = split[7];
                long value = Long.parseLong(split[8]);

                if (condition.equals(">") && acc > value ||
                        condition.equals("<") && acc < value) {
                    acc = number;
                }
            } else {
                acc = number;
            }
        }

        return String.valueOf(acc);
    }




    public String part2() {
        List<String> input = new ArrayList<>(getInput());
        Collections.reverse(input);

        List<Range> ranges = new ArrayList<>();
        ranges.add(Range.point(2026));

        for (String in : input) {
            String[] split = in.trim().split("\\s+");

            Linear result = calculate(split);

            List<Range> next = new ArrayList<>();

            List<Range> yes = List.of(Range.all());
            List<Range> no = List.of();

            if (split.length >= 9) {
                Linear left = Linear.parse(split[6]);
                Linear right = Linear.parse(split[8]);
                Operator operator = Operator.parse(split[7]);

                yes = Range.condition(left, right, operator);
                no = Range.condition(left, right, operator.negate());
            }

            for (Range target : ranges) {
                for (Range valid : yes) {
                    for (Range previous : target.reverse(result)) {
                        Range intersection = previous.intersect(valid);

                        if (intersection != null) {
                            next.add(intersection);
                        }
                    }
                }

                for (Range valid : no) {
                    Range intersection = target.intersect(valid);

                    if (intersection != null) {
                        next.add(intersection);
                    }
                }
            }

            ranges = Range.mergeAll(next);
        }

        BigInteger count = BigInteger.ZERO;

        for (Range range : ranges) {
            if (range.min() == null || range.max() == null) {
                return "Infinite";
            }

            count = count.add(range.size());
        }

        return count.toString();
    }

    private Linear calculate(String[] split) {
        Linear a = Linear.parse(split[2]);
        Linear b = Linear.parse(split[4]);

        return switch (split[3]) {
            case "+" -> a.add(b);
            case "-" -> a.subtract(b);
            default -> throw new IllegalArgumentException(split[3]);
        };
    }







}