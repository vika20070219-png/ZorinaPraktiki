package practice04.recursion;

import java.util.Scanner;

public class Task12 {
    private static final class Reader {
        private final Scanner input = new Scanner(System.in);

        void printOddValues() {
            int value = input.nextInt();
            if (value == 0) {
                return;
            }
            if (value % 2 != 0) {
                System.out.println(value);
            }
            printOddValues();
        }
    }

    public static void main(String[] args) {
        new Reader().printOddValues();
    }
}
