package practice01.concrete;

import java.util.Locale;

public class TestShapeTypes {
    public static void main(String[] args) {
        Shape[] figures = {new Circle(2), new Rectangle(3, 5), new Square(4)};
        for (Shape figure : figures) {
            System.out.printf(Locale.ROOT, "%s %s -> S=%.2f, P=%.2f%n",
                    figure.getType(), figure, figure.getArea(), figure.getPerimeter());
        }
    }
}
