package practice01.basics;

public class CommandLine {
    public static void main(String[] args) {
        for (int index = 0; index < args.length; index++) {
            System.out.printf("%d. %s%n", index + 1, args[index]);
        }
    }
}
