package practice04.recursion;

import java.util.Scanner;

public class Task13 {
    private static final class Reader {
        private final Scanner input = new Scanner(System.in);

        void printOddPositions() {
            int value = input.nextInt();
            if (value == 0) {
                return;
            }
            System.out.println(value);
            skipEvenPosition();
        }

        private void skipEvenPosition() {
            if (input.nextInt() != 0) {
                printOddPositions();
            }
        }
    }

    public static void main(String[] args) {
        new Reader().printOddPositions();
    }
}
