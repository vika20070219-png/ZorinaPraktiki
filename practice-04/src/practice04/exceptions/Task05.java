package practice04.exceptions;

public class Task05 {
    static String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("Ключ в getDetails равен null.");
        }
        return "Данные для " + key;
    }

    static void getDetailsWithCatch(String key) {
        try {
            System.out.println(getDetails(key));
        } catch (NullPointerException exception) {
            System.out.println("Перехват внутри метода: " + exception.getMessage());
        }
    }

    public static void main(String[] args) {
        if (args.length == 1 && args[0].equals("raw")) {
            System.out.println(getDetails(null));
            return;
        }
        getDetailsWithCatch(null);
        getDetailsWithCatch("student");
    }
}
