package practice02.store;

public record Processor(String model, int cores) {
    public Processor {
        if (model.isBlank() || cores <= 0) {
            throw new IllegalArgumentException("Укажите модель процессора и положительное число ядер.");
        }
    }
}
