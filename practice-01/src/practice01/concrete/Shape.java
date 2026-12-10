package practice01.concrete;

public class Shape {
    public String getType() {
        return "Shape";
    }

    public double getArea() {
        return 0;
    }

    public double getPerimeter() {
        return 0;
    }

    @Override
    public String toString() {
        return getType();
    }
}
