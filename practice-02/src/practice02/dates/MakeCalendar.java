package practice02.dates;

import java.util.Calendar;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class MakeCalendar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите год, месяц, день, часы и минуты:");
        try {
            int year = input.nextInt();
            int month = input.nextInt();
            int day = input.nextInt();
            int hour = input.nextInt();
            int minute = input.nextInt();

            Calendar calendar = new GregorianCalendar();
            calendar.clear();
            calendar.setLenient(false);
            calendar.set(year, month - 1, day, hour, minute);
            Date date = calendar.getTime();

            SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss", DateInput.RUSSIAN);
            System.out.println("Date: " + format.format(date));
            System.out.printf("Calendar: %02d.%02d.%04d %02d:%02d:%02d%n",
                    calendar.get(Calendar.DAY_OF_MONTH), calendar.get(Calendar.MONTH) + 1,
                    calendar.get(Calendar.YEAR), calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE), calendar.get(Calendar.SECOND));
        } catch (InputMismatchException exception) {
            System.out.println("Введите пять целых чисел.");
        } catch (NoSuchElementException exception) {
            System.out.println("Не хватает чисел.");
        } catch (IllegalArgumentException exception) {
            System.out.println("Несуществующая дата или время.");
        }
    }
}
