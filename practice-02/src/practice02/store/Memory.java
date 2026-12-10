package practice02.store;

public record Memory(int gigabytes) {
    public Memory {
        if (gigabytes <= 0) {
            throw new IllegalArgumentException("Объём памяти должен быть положительным.");
        }
    }
}
