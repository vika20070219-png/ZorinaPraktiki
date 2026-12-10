package practice01.basics;

import java.math.BigInteger;

public class Factorial {
    public static BigInteger factorial(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Число должно быть неотрицательным.");
        }
        BigInteger result = BigInteger.ONE;
        for (long factor = 2; factor <= number; factor++) {
            result = result.multiply(BigInteger.valueOf(factor));
        }
        return result;
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            for (int number : new int[]{0, 5, 21}) {
                printFactorial(number);
            }
            return;
        }
        try {
            printFactorial(Integer.parseInt(args[0]));
        } catch (NumberFormatException exception) {
            System.out.println("Введите целое число.");
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }

    private static void printFactorial(int number) {
        System.out.printf("%d! = %s%n", number, factorial(number));
    }
}
