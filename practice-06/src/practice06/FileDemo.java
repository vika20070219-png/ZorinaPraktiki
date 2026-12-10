package practice06;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.APPEND;
import static java.nio.file.StandardOpenOption.CREATE_NEW;
import static java.nio.file.StandardOpenOption.TRUNCATE_EXISTING;
import static java.nio.file.StandardOpenOption.WRITE;

public class FileDemo {
    public static void main(String[] args) {
        if (args.length != 2 || !validCommand(args[0])) {
            System.err.println("Укажите команду write, read, replace или append и путь к файлу.");
            System.exit(1);
        }
        try {
            Path path = Path.of(args[1]);
            if (args[0].equals("read")) {
                System.out.print(Files.readString(path));
                return;
            }

            Scanner input = new Scanner(System.in);
            if (!input.hasNextLine()) {
                System.err.println("Введите строку текста.");
                System.exit(1);
            }
            String line = input.nextLine() + System.lineSeparator();
            switch (args[0]) {
                case "write" -> Files.writeString(path, line, CREATE_NEW, WRITE);
                case "replace" -> Files.writeString(path, line, TRUNCATE_EXISTING, WRITE);
                case "append" -> Files.writeString(path, lineBreakIfNeeded(path) + line, APPEND);
            }
        } catch (IOException | IllegalArgumentException exception) {
            System.err.println("Ошибка работы с файлом: " + exception.getMessage());
            System.exit(1);
        }
    }

    private static boolean validCommand(String command) {
        return switch (command) {
            case "write", "read", "replace", "append" -> true;
            default -> false;
        };
    }

    private static String lineBreakIfNeeded(Path path) throws IOException {
        try (var channel = Files.newByteChannel(path)) {
            long length = channel.size();
            if (length == 0) {
                return "";
            }
            ByteBuffer last = ByteBuffer.allocate(1);
            channel.position(length - 1);
            if (channel.read(last) == 1 && last.get(0) == '\n') {
                return "";
            }
            return System.lineSeparator();
        }
    }
}
