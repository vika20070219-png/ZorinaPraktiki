package practice04.exceptions;

import java.util.Scanner;

public class Task07 {
    static String getDetails(String key) throws Exception {
        if (key.isBlank()) {
            throw new Exception("Ключ пуст.");
        }
        return "Данные для " + key;
    }

    static void printDetails(String key) throws Exception {
        System.out.println(getDetails(key));
    }

    static void getKey(Scanner input) throws Exception {
        if (input.hasNextLine()) {
            printDetails(input.nextLine());
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите ключ:");
        try {
            getKey(input);
        } catch (Exception exception) {
            System.out.println("Перехват в main: " + exception.getMessage());
        }
    }
}
