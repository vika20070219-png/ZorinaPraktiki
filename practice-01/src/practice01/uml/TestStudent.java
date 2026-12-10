package practice01.uml;

public class TestStudent {
    public static void main(String[] args) {
        Student[] students = {new Student("Ирина", 4.0), new Student("Павел", 4.5)};
        for (Student student : students) {
            System.out.println(student.getName());
            student.printGrade();
        }
    }
}
