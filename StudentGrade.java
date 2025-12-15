import java.util.Scanner;
import java.util.ArrayList;

class Student {
    private String name;
    private String id;
    private ArrayList<Double> grades;

    // Constructor
    public Student(String name, String id) {
        this.name = name;
        this.id = id;
        this.grades = new ArrayList<>();
    }

    public void addGrade(double grade) {
        grades.add(grade);
    }

    public double getAverage() {
        if (grades.isEmpty()) {
            return 0.0;
        }

        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }

        double avg = sum / grades.size();
        return Math.round(avg * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return "Student: " + name + " (" + id + ")";
    }
}

public class StudentGrade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String name = scanner.nextLine();
        String id = scanner.nextLine();

        Student student = new Student(name, id);

        // Read grades (space-separated)
        String[] gradeInputs = scanner.nextLine().split(" ");
        for (String g : gradeInputs) {
            student.addGrade(Double.parseDouble(g));
        }

        System.out.println(student);
        System.out.println("Average: " + student.getAverage());

        scanner.close();
    }
}