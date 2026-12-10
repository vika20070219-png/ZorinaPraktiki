package practice03.objects;

import java.util.Arrays;
import java.util.Random;

public class SelectionSortDemo {
    static void sort(int[] values) {
        for (int i = 0; i < values.length - 1; i++) {
            int smallest = i;
            for (int j = i + 1; j < values.length; j++) {
                if (values[j] < values[smallest]) {
                    smallest = j;
                }
            }
            if (smallest != i) {
                int saved = values[i];
                values[i] = values[smallest];
                values[smallest] = saved;
            }
        }
    }

    public static void main(String[] args) {
        int[] values = new Random(73).ints(100_000, -100_000, 100_001).toArray();
        int[] expected = values.clone();
        StopWatch watch = new StopWatch();
        sort(values);
        watch.stop();

        Arrays.sort(expected);
        if (!Arrays.equals(values, expected)) {
            throw new IllegalStateException("Массив отсортирован неверно.");
        }
        System.out.printf("Чисел: %d%nПервое: %d, последнее: %d%nВремя сортировки: %d мс%n",
                values.length, values[0], values[values.length - 1], watch.getElapsedTime());
    }
}
