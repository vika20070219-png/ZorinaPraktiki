package practice02.math;

public class MathFunc implements MathCalculable {
    @Override
    public double power(double base, int exponent) {
        return Math.pow(base, exponent);
    }

    @Override
    public double modulus(double real, double imaginary) {
        return Math.hypot(real, imaginary);
    }

    public double circumference(double radius) {
        if (!Double.isFinite(radius) || radius < 0) {
            throw new IllegalArgumentException("Радиус должен быть конечным и неотрицательным.");
        }
        return 2 * PI * radius;
    }
}
