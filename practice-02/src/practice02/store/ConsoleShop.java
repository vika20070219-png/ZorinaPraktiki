package practice02.store;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class ConsoleShop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Shop shop = new Shop();
        ComputerInput computerInput = ConsoleShop::parseComputer;
        System.out.println("add марка|модель|процессор|ядра|ГБ|дюймы");
        System.out.println("find марка|минимум ГБ; remove марка|модель; list; exit");
        System.out.println("Марки: " + Arrays.toString(Brand.values()));

        while (input.hasNextLine()) {
            String[] command = input.nextLine().strip().split("\\s+", 2);
            String arguments = command.length == 2 ? command[1] : "";
            try {
                switch (command[0].toLowerCase(Locale.ROOT)) {
                    case "add" -> System.out.println(shop.add(computerInput.read(arguments))
                            ? "Компьютер добавлен." : "Эта модель уже есть.");
                    case "find" -> {
                        String[] parts = fields(arguments, 2);
                        int minimumMemory = Integer.parseInt(parts[1]);
                        if (minimumMemory < 0) {
                            throw new IllegalArgumentException("Минимальный объём памяти не может быть отрицательным.");
                        }
                        print(shop.find(brand(parts[0]), minimumMemory));
                    }
                    case "remove" -> {
                        String[] parts = fields(arguments, 2);
                        System.out.println(shop.remove(brand(parts[0]), parts[1])
                                ? "Компьютер удалён." : "Компьютер не найден.");
                    }
                    case "list" -> print(shop.list());
                    case "exit" -> {
                        return;
                    }
                    default -> System.out.println("Неизвестная команда.");
                }
            } catch (IllegalArgumentException exception) {
                System.out.println("Ошибка ввода: " + exception.getMessage());
            }
        }
    }

    private static Computer parseComputer(String line) {
        String[] parts = fields(line, 6);
        return new Computer(brand(parts[0]), parts[1],
                new Processor(parts[2], Integer.parseInt(parts[3])),
                new Memory(Integer.parseInt(parts[4])),
                new Monitor(Double.parseDouble(parts[5])));
    }

    private static String[] fields(String line, int count) {
        String[] fields = line.split("\\|", -1);
        if (fields.length != count) {
            throw new IllegalArgumentException("Укажите " + count + " полей через |.");
        }
        return Arrays.stream(fields).map(String::strip).toArray(String[]::new);
    }

    private static Brand brand(String value) {
        return Brand.valueOf(value.toUpperCase(Locale.ROOT));
    }

    private static void print(List<Computer> computers) {
        if (computers.isEmpty()) {
            System.out.println("Компьютеры не найдены.");
        }
        computers.forEach(System.out::println);
    }
}
