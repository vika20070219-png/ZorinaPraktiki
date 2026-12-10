package practice04.exceptions;

public class Task06 {
    static void printMessage(String key, boolean handle) {
        try {
            System.out.println(Task05.getDetails(key));
        } catch (NullPointerException exception) {
            if (!handle) {
                throw exception;
            }
            System.out.println("Перехват в printMessage: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("raw")) {
            printMessage(null, false);
            return;
        }
        printMessage("student", true);
        printMessage(null, true);
        System.out.println("Программа продолжила работу.");
    }
}
