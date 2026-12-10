package practice01.figures;

public class Circle extends Shape {
    private double radius;

    public Circle() {
        this(1);
    }

    public Circle(double radius) {
        this(radius, "blue", false);
    }

    public Circle(double radius, String color, boolean filled) {
        super(color, filled);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "Circle[%s, radius=%s]".formatted(super.toString(), radius);
    }
}
