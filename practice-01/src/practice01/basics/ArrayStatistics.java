package practice01.basics;

import java.util.Scanner;

public class ArrayStatistics {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите длину массива:");
        if (!input.hasNextInt()) {
            System.out.println("Длина должна быть целым числом.");
            return;
        }
        int size = input.nextInt();
        if (size <= 0) {
            System.out.println("Длина должна быть положительной.");
            return;
        }

        int[] values = new int[size];
        System.out.println("Введите элементы массива:");
        int index = 0;
        long sum = 0;
        do {
            if (!input.hasNextInt()) {
                System.out.println("Требуется " + size + " целых чисел.");
                return;
            }
            values[index] = input.nextInt();
            sum += values[index];
            index++;
        } while (index < size);

        int min = values[0];
        int max = values[0];
        index = 1;
        while (index < size) {
            min = Math.min(min, values[index]);
            max = Math.max(max, values[index]);
            index++;
        }
        System.out.println("Сумма: " + sum);
        System.out.println("Минимум: " + min);
        System.out.println("Максимум: " + max);
    }
}
