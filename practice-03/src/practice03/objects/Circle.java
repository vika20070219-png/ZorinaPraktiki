package practice03.objects;

public record Circle(double radius) {
    public Circle {
        if (!Double.isFinite(radius) || radius < 0) {
            throw new IllegalArgumentException("Радиус должен быть конечным и неотрицательным.");
        }
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }
}
