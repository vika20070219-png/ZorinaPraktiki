package practice05;

import java.util.Arrays;

public class Task01 {
    static void insertionSort(Student[] students) {
        for (int i = 1; i < students.length; i++) {
            Student current = students[i];
            int position = i;
            while (position > 0 && students[position - 1].idNumber() > current.idNumber()) {
                students[position] = students[position - 1];
                position--;
            }
            students[position] = current;
        }
    }

    private static String ids(Student[] students) {
        return Arrays.toString(Arrays.stream(students).mapToInt(Student::idNumber).toArray());
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student(117, "Лидия", 4.1), new Student(104, "Полина", 4.8),
            new Student(129, "Никита", 4.4), new Student(111, "София", 4.6)
        };
        System.out.println("До: " + ids(students));
        insertionSort(students);
        System.out.println("После: " + ids(students));
    }
}
