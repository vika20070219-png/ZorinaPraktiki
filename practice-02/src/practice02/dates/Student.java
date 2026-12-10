package practice02.dates;

import java.time.LocalDate;

public class Student {
    private final String fullName;
    private final LocalDate birthDate;

    public Student(String fullName, LocalDate birthDate) {
        this.fullName = fullName;
        this.birthDate = birthDate;
    }

    public String formatBirthDate(String pattern) {
        return birthDate.format(DateInput.formatter(pattern));
    }

    @Override
    public String toString() {
        return fullName + ", " + formatBirthDate("dd MMM uuuu");
    }
}
