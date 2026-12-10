package practice02.temperature;

import java.util.Locale;
import java.util.Scanner;

public class TestTemperature {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in).useLocale(Locale.ROOT);
        System.out.println("Введите температуру в °C (дробная часть через точку):");
        if (!input.hasNextDouble()) {
            System.out.println("Введите число.");
            return;
        }
        double celsius = input.nextDouble();
        if (!Double.isFinite(celsius) || celsius < -273.15) {
            System.out.println("Температура должна быть конечной и не ниже -273.15 °C.");
            return;
        }

        Convertable kelvin = value -> value + 273.15;
        Convertable fahrenheit = value -> value * 9.0 / 5.0 + 32;
        System.out.printf(Locale.ROOT, "%.2f K%n%.2f °F%n",
                kelvin.convert(celsius), fahrenheit.convert(celsius));
    }
}
