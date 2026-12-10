package practice02.dates;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import java.util.Date;
import java.util.Scanner;

public class DeveloperDates {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите дату и время получения (дд.мм.гггг чч:мм):");
        if (!input.hasNextLine()) {
            return;
        }
        try {
            LocalDateTime received = LocalDateTime.parse(input.nextLine().strip(), DateInput.MINUTE);
            Date submitted = new Date();
            LocalDateTime submittedLocal = LocalDateTime.ofInstant(submitted.toInstant(), ZoneId.systemDefault());
            System.out.println("Разработчик: Калмыкова");
            System.out.println("Получено: " + received.format(DateInput.MINUTE));
            System.out.println("Сдано: " + submittedLocal.format(DateInput.SECOND));
        } catch (DateTimeParseException exception) {
            System.out.println("Некорректная дата или время.");
        }
    }
}
