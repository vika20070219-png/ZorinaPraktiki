package practice02.dates;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class CompareDates {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите дату и время (дд.мм.гггг чч:мм):");
        if (!input.hasNextLine()) {
            return;
        }
        try {
            LocalDateTime entered = LocalDateTime.parse(
                    input.nextLine().strip(), DateInput.MINUTE);
            LocalDateTime now = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);
            System.out.println("Системное время: " + now.format(DateInput.MINUTE));
            if (entered.isBefore(now)) {
                System.out.println("Введённое время раньше системного.");
            } else if (entered.isAfter(now)) {
                System.out.println("Введённое время позже системного.");
            } else {
                System.out.println("Время совпадает с точностью до минуты.");
            }
        } catch (DateTimeParseException exception) {
            System.out.println("Некорректная дата или время.");
        }
    }
}
