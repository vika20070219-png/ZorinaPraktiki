package practice02.movement;

public class TestMovement {
    public static void main(String[] args) {
        Movable point = new MovablePoint(2, 1, 3, 2);
        point.moveRight();
        point.moveUp();
        System.out.println("Точка: " + point);

        Movable circle = new MovableCircle(8, 6, 2, 3, 4);
        circle.moveLeft();
        circle.moveDown();
        System.out.println("Круг: " + circle);

        MovableRectangle rectangle = new MovableRectangle(1, 5, 4, 2, 2, 1, 2, 1);
        System.out.println("SpeedTest(): " + rectangle.SpeedTest());
        rectangle.moveRight();
        rectangle.moveUp();
        System.out.println("Прямоугольник: " + rectangle);
        rectangle.moveLeft();
        rectangle.moveDown();
        System.out.println("Обратный ход: " + rectangle);

        try {
            new MovableRectangle(1, 5, 4, 2, 2, 1, 3, 1);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
