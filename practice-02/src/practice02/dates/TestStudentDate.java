package practice02.dates;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class TestStudentDate {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите учебную дату рождения (дд.мм.гггг):");
        if (!input.hasNextLine()) {
            return;
        }
        try {
            LocalDate birthday = LocalDate.parse(input.nextLine().strip(), DateInput.DATE);
            Student student = new Student("Мария Петрова", birthday);
            System.out.println(student);
            System.out.println("Короткий: " + student.formatBirthDate("dd.MM.uu"));
            System.out.println("Средний: " + student.formatBirthDate("dd MMM uuuu"));
            System.out.println("Полный: " + student.formatBirthDate("EEEE, d MMMM uuuu"));
        } catch (DateTimeParseException exception) {
            System.out.println("Некорректная дата.");
        }
    }
}
