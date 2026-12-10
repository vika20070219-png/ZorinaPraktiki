package practice03.gui;

import java.math.BigDecimal;
import java.math.MathContext;

final class Arithmetic {
    private Arithmetic() {}

    static BigDecimal apply(BigDecimal left, char operator, BigDecimal right) {
        return switch (operator) {
            case '+' -> left.add(right);
            case '-' -> left.subtract(right);
            case '*' -> left.multiply(right);
            case '/' -> left.divide(right, MathContext.DECIMAL128);
            default -> throw new IllegalArgumentException("Неизвестная операция");
        };
    }

    static String display(BigDecimal value) {
        return value.stripTrailingZeros().toPlainString();
    }
}
