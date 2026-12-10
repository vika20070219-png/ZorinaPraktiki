package practice05;

import java.util.ArrayList;
import java.util.List;

public class Task03 {
    static List<Student> sortTogether(List<Student> first, List<Student> second) {
        List<Student> combined = new ArrayList<>(first);
        combined.addAll(second);
        return mergeSort(combined);
    }

    private static List<Student> mergeSort(List<Student> students) {
        if (students.size() < 2) {
            return students;
        }
        int middle = students.size() / 2;
        return merge(mergeSort(students.subList(0, middle)),
                mergeSort(students.subList(middle, students.size())));
    }

    private static List<Student> merge(List<Student> left, List<Student> right) {
        List<Student> result = new ArrayList<>(left.size() + right.size());
        int i = 0;
        int j = 0;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).idNumber() <= right.get(j).idNumber()) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }
        result.addAll(left.subList(i, left.size()));
        result.addAll(right.subList(j, right.size()));
        return result;
    }

    public static void main(String[] args) {
        List<Student> first = List.of(new Student(121, "Лидия", 4.1), new Student(104, "Полина", 4.8));
        List<Student> second = List.of(new Student(129, "Никита", 4.4), new Student(106, "София", 4.6));
        for (Student student : sortTogether(first, second)) {
            System.out.println(student.idNumber() + " " + student.name());
        }
    }
}
