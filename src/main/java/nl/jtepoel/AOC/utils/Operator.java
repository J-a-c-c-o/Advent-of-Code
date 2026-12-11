package nl.jtepoel.AOC.utils;

public enum Operator {
    GT, GE, LT, LE, EQ, NEQ;

    public static Operator parse(String operator) {
        return switch (operator) {
            case ">"  -> GT;
            case ">=" -> GE;
            case "<"  -> LT;
            case "<=" -> LE;
            case "==" -> EQ;
            case "!=" -> NEQ;
            default -> throw new IllegalArgumentException("Unknown operator: " + operator);
        };
    }

    public Operator negate() {
        return switch (this) {
            case GT -> LE;
            case GE -> LT;
            case LT -> GE;
            case LE -> GT;
            case EQ -> NEQ;
            case NEQ -> EQ;
        };
    }
}