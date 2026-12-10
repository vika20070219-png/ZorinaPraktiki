package practice04.exceptions;

import java.util.Scanner;

public class Task03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            Division.printResult(input);
        } catch (Exception exception) {
            System.out.println("Общий catch: " + exception.getClass().getSimpleName());
        }
    }
}
