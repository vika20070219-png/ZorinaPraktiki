package practice01.basics;

public class ArrayAverage {
    public static void main(String[] args) {
        int[] values = {8, -3, 12, 4};
        long sum = 0;
        for (int value : values) {
            sum += value;
        }
        System.out.println("Сумма: " + sum);
        System.out.println("Среднее: " + (double) sum / values.length);
    }
}
