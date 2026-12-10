package practice04.exceptions;

import java.util.Scanner;

public class Task04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            Division.printResult(input);
        } catch (NumberFormatException exception) {
            Division.printFormatError();
        } catch (ArithmeticException exception) {
            Division.printZeroError();
        } finally {
            System.out.println("finally: попытка ввода завершена.");
        }
    }
}
