package practice05;

import java.util.Comparator;

public class SortingStudentsByGPA implements Comparator<Student> {
    @Override
    public int compare(Student first, Student second) {
        int byGpa = Double.compare(second.gpa(), first.gpa());
        return byGpa == 0 ? Integer.compare(first.idNumber(), second.idNumber()) : byGpa;
    }
}
