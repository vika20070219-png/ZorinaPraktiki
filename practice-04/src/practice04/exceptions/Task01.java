package practice04.exceptions;

public class Task01 {
    public static void main(String[] args) {
        int divisor = 0;
        if (args.length == 1 && args[0].equals("raw")) {
            System.out.println(2 / divisor);
            return;
        }
        try {
            System.out.println(2 / divisor);
        } catch (ArithmeticException exception) {
            Division.printZeroError();
        }
        System.out.println("Деление double: " + 2.0 / divisor);
    }
}
