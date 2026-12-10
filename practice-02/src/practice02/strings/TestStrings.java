package practice02.strings;

import java.util.Scanner;

public class TestStrings {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите строку:");
        String text = input.hasNextLine() ? input.nextLine() : "";
        StringOperations operations = new ProcessStrings();
        System.out.println("Число символов: " + operations.count(text));
        System.out.println("Нечётные позиции: " + operations.oddPositions(text));
        System.out.println("Обратный порядок: " + operations.reverse(text));
    }
}
