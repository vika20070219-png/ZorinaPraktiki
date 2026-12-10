package practice01.uml;

public class TestBall {
    public static void main(String[] args) {
        Ball ball = new Ball();
        System.out.println(ball);
        ball.setXY(12.5, 8);
        System.out.println(ball);
        ball.move(3, -2.5);
        System.out.println(ball);
        System.out.printf("x=%s, y=%s%n", ball.getX(), ball.getY());
    }
}
