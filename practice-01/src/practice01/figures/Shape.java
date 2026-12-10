package practice01.figures;

public abstract class Shape {
    protected String color;
    protected boolean filled;

    protected Shape() {
        this("blue", false);
    }

    protected Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public abstract double getArea();
    public abstract double getPerimeter();

    @Override
    public String toString() {
        return "color=%s, filled=%s".formatted(color, filled);
    }
}
