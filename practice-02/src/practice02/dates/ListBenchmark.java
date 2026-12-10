package practice02.dates;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;

public class ListBenchmark {
    private static final int SIZE = 10_000;
    private static final int OPERATIONS = 500;
    private static final int TRIALS = 7;

    private enum Operation {
        APPEND("Добавление в конец"), INSERT("Вставка в середину"),
        REMOVE("Удаление из середины"), FIND("Поиск по значению");

        private final String label;

        Operation(String label) {
            this.label = label;
        }

        int run(List<LocalDate> dates, LocalDate marker) {
            return switch (this) {
                case APPEND -> {
                    for (int i = 0; i < OPERATIONS; i++) {
                        dates.add(marker);
                    }
                    yield dates.size();
                }
                case INSERT -> {
                    for (int i = 0; i < OPERATIONS; i++) {
                        dates.add(SIZE / 2, marker);
                    }
                    yield dates.size();
                }
                case REMOVE -> {
                    for (int i = 0; i < OPERATIONS; i++) {
                        dates.remove(SIZE / 2);
                    }
                    yield dates.size();
                }
                case FIND -> {
                    int found = 0;
                    for (int i = 0; i < OPERATIONS; i++) {
                        if (dates.contains(marker)) {
                            found++;
                        }
                    }
                    yield found;
                }
            };
        }

        int expected() {
            return switch (this) {
                case APPEND, INSERT -> SIZE + OPERATIONS;
                case REMOVE -> SIZE - OPERATIONS;
                case FIND -> OPERATIONS;
            };
        }
    }

    public static void main(String[] args) {
        LocalDate first = LocalDate.of(2000, 1, 1);
        List<LocalDate> sample = new ArrayList<>(SIZE);
        for (int i = 0; i < SIZE; i++) {
            sample.add(first.plusDays(i));
        }
        LocalDate marker = sample.get(SIZE - 2);
        System.out.printf("Дат: %d; операций в серии: %d%n", SIZE, OPERATIONS);
        System.out.println("Операция | ArrayList (мкс) | LinkedList (мкс)");
        for (Operation operation : Operation.values()) {
            double array = median(ArrayList::new, sample, marker, operation);
            double linked = median(LinkedList::new, sample, marker, operation);
            System.out.printf(Locale.ROOT, "%s | %.2f | %.2f%n", operation.label, array, linked);
        }
    }

    private static double median(Function<List<LocalDate>, List<LocalDate>> factory,
                                 List<LocalDate> sample, LocalDate marker, Operation operation) {
        for (int i = 0; i < 3; i++) {
            timed(factory.apply(sample), marker, operation);
        }
        long[] times = new long[TRIALS];
        for (int i = 0; i < TRIALS; i++) {
            times[i] = timed(factory.apply(sample), marker, operation);
        }
        Arrays.sort(times);
        return times[TRIALS / 2] / 1000.0;
    }

    private static long timed(List<LocalDate> list, LocalDate marker, Operation operation) {
        long start = System.nanoTime();
        int result = operation.run(list, marker);
        long elapsed = System.nanoTime() - start;
        if (result != operation.expected()) {
            throw new IllegalStateException(
                    "Неверный результат для " + operation.label);
        }
        return elapsed;
    }
}
