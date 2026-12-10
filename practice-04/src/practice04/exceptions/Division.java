package practice04.exceptions;

import java.util.Scanner;

final class Division {
    private Division() {}

    static void printResult(Scanner input) {
        System.out.println("Введите целый делитель:");
        int divisor = Integer.parseInt(input.hasNextLine() ? input.nextLine().strip() : "");
        System.out.println("Результат: " + 2 / divisor);
    }

    static void printFormatError() {
        System.out.println("NumberFormatException: требуется целое число.");
    }

    static void printZeroError() {
        System.out.println("ArithmeticException: деление на ноль.");
    }
}
