package practice04.exceptions;

import java.util.Scanner;

public class Task08 {
    static void getKey(Scanner input) {
        while (true) {
            System.out.println("Введите ключ:");
            if (!input.hasNextLine()) {
                System.out.println("Ввод завершён.");
                return;
            }
            String key = input.nextLine();
            try {
                Task07.printDetails(key);
                return;
            } catch (Exception exception) {
                System.out.println(exception.getMessage() + " Повторите ввод.");
            }
        }
    }

    public static void main(String[] args) {
        getKey(new Scanner(System.in));
    }
}
