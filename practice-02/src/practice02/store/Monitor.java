package practice02.store;

public record Monitor(double inches) {
    public Monitor {
        if (!Double.isFinite(inches) || inches <= 0) {
            throw new IllegalArgumentException("Диагональ должна быть положительным конечным числом.");
        }
    }
}
