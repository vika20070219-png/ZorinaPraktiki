package practice04.exceptions;

import java.util.Scanner;

public class Task02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        if (args.length == 1 && args[0].equals("raw")) {
            Division.printResult(input);
            return;
        }
        try {
            Division.printResult(input);
        } catch (NumberFormatException exception) {
            Division.printFormatError();
        } catch (ArithmeticException exception) {
            Division.printZeroError();
        }
    }
}
