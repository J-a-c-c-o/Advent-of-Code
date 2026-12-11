package nl.jtepoel.AOC.utils;

import java.math.BigInteger;

public record Linear(BigInteger a, BigInteger b) {

    public static Linear variable() {
        return new Linear(BigInteger.ONE, BigInteger.ZERO);
    }

    public static Linear of(long value) {
        return of(BigInteger.valueOf(value));
    }

    public static Linear of(BigInteger value) {
        return new Linear(BigInteger.ZERO, value);
    }

    public static Linear parse(String value) {
        try {
            return of(new BigInteger(value));
        } catch (NumberFormatException e) {
            return variable();
        }
    }

    public Linear add(Linear other) {
        return new Linear(
                a.add(other.a),
                b.add(other.b)
        );
    }

    public Linear subtract(Linear other) {
        return new Linear(
                a.subtract(other.a),
                b.subtract(other.b)
        );
    }

    public Linear negate() {
        return new Linear(a.negate(), b.negate());
    }

    public boolean isConstant() {
        return a.signum() == 0;
    }

    public BigInteger evaluate(BigInteger x) {
        return a.multiply(x).add(b);
    }

}
