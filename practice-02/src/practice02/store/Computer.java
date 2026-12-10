package practice02.store;

public record Computer(Brand brand, String model, Processor processor, Memory memory, Monitor monitor) {
    public Computer {
        if (model.isBlank()) {
            throw new IllegalArgumentException("Укажите модель компьютера.");
        }
    }

    @Override
    public String toString() {
        return "%s %s | %s, ядер: %d | %d ГБ | %s дюйма".formatted(
                brand, model, processor.model(), processor.cores(), memory.gigabytes(), monitor.inches());
    }
}
