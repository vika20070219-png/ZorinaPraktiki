package practice01.uml;

public class Student {
    private final String name;
    private final double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public void printGrade() {
        System.out.println("Оценка: " + grade);
    }
}
