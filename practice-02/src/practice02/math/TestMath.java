package practice02.math;

import java.util.Locale;

public class TestMath {
    public static void main(String[] args) {
        MathFunc functions = new MathFunc();
        MathCalculable calculations = functions;
        System.out.printf(Locale.ROOT, "2^(-3) = %.3f%n", calculations.power(2, -3));
        System.out.printf(Locale.ROOT, "|3 + 4i| = %.2f%n", calculations.modulus(3, 4));
        System.out.printf(Locale.ROOT, "Длина при r=2: %.4f%n", functions.circumference(2));
    }
}
