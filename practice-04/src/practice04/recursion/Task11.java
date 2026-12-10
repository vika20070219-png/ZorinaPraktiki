package practice04.recursion;

import java.util.Scanner;

public class Task11 {
    private static final class Reader {
        private final Scanner input = new Scanner(System.in);

        int count() {
            int value = input.nextInt();
            if (value != 0) {
                return (value == 1 ? 1 : 0) + count();
            }
            return afterZero();
        }

        private int afterZero() {
            int value = input.nextInt();
            if (value == 0) {
                return 0;
            }
            return (value == 1 ? 1 : 0) + count();
        }
    }

    public static void main(String[] args) {
        System.out.println(new Reader().count());
    }
}
