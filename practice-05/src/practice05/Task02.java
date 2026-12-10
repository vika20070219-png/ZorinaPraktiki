package practice05;

import java.util.Comparator;

public class Task02 {
    static void quickSort(Student[] students, Comparator<Student> order) {
        quickSort(students, 0, students.length - 1, order);
    }

    private static void quickSort(Student[] students, int low, int high, Comparator<Student> order) {
        if (low >= high) {
            return;
        }
        Student pivot = students[low + (high - low) / 2];
        int left = low;
        int right = high;
        while (left <= right) {
            while (order.compare(students[left], pivot) < 0) {
                left++;
            }
            while (order.compare(students[right], pivot) > 0) {
                right--;
            }
            if (left <= right) {
                Student saved = students[left];
                students[left] = students[right];
                students[right] = saved;
                left++;
                right--;
            }
        }
        quickSort(students, low, right, order);
        quickSort(students, left, high, order);
    }

    public static void main(String[] args) {
        Student[] students = {
            new Student(117, "Лидия", 4.1), new Student(129, "Никита", 4.8),
            new Student(111, "София", 4.6), new Student(104, "Полина", 4.8)
        };
        quickSort(students, new SortingStudentsByGPA());
        for (Student student : students) {
            System.out.printf(java.util.Locale.ROOT, "%d %s %.1f%n",
                    student.idNumber(), student.name(), student.gpa());
        }
    }
}
