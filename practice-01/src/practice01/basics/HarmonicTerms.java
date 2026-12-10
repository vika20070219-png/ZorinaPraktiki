package practice01.basics;

import java.util.Locale;

public class HarmonicTerms {
    public static void main(String[] args) {
        for (int denominator = 1; denominator <= 10; denominator++) {
            System.out.printf(Locale.ROOT, "%2d  %.4f%n", denominator, 1.0 / denominator);
        }
    }
}
