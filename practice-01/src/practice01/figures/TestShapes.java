package practice01.figures;

import java.util.Locale;

public class TestShapes {
    public static void main(String[] args) {
        Shape circle = new Circle(5.5, "RED", false);
        Shape rectangle = new Rectangle(1, 2, "RED", false);
        Shape square = new Square(6.6);
        for (Shape shape : new Shape[]{circle, rectangle, square}) {
            System.out.printf(Locale.ROOT, "%s -> S=%.2f, P=%.2f%n",
                    shape, shape.getArea(), shape.getPerimeter());
        }
        System.out.printf("Цвет круга: %s, заливка: %s%n", circle.getColor(), circle.isFilled());
        System.out.println("Радиус: " + ((Circle) circle).getRadius());
        System.out.println("Длина прямоугольника: " + ((Rectangle) rectangle).getLength());

        Rectangle squareAsRectangle = (Rectangle) square;
        System.out.println("Длина квадрата: " + squareAsRectangle.getLength());
        Square squareObject = (Square) squareAsRectangle;
        System.out.println("Сторона квадрата: " + squareObject.getSide());
        squareAsRectangle.setLength(3);
        System.out.printf("После setLength(3): %s × %s%n",
                squareObject.getWidth(), squareObject.getLength());
    }
}
