package practice01.figures;

public class Rectangle extends Shape {
    private double width;
    private double length;

    public Rectangle() {
        this(1, 1);
    }

    public Rectangle(double width, double length) {
        this(width, length, "blue", false);
    }

    public Rectangle(double width, double length, String color, boolean filled) {
        super(color, filled);
        this.width = width;
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    @Override
    public double getArea() {
        return width * length;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + length);
    }

    @Override
    public String toString() {
        return "Rectangle[%s, width=%s, length=%s]".formatted(super.toString(), width, length);
    }
}
