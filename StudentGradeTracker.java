import java.util.*;

class Student {
    String name;
    int grade;

    Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter grade: ");
            int grade = sc.nextInt();
            sc.nextLine();

            students.add(new Student(name, grade));
        }

        int sum = 0, highest = Integer.MIN_VALUE, lowest = Integer.MAX_VALUE;

        for (Student s : students) {
            sum += s.grade;
            highest = Math.max(highest, s.grade);
            lowest = Math.min(lowest, s.grade);
        }

        double average = (double) sum / students.size();

        System.out.println("\n--- Student Report ---");
        for (Student s : students) {
            System.out.println(s.name + " : " + s.grade);
        }

        System.out.println("Average Score: " + average);
        System.out.println("Highest Score: " + highest);
        System.out.println("Lowest Score: " + lowest);
    }
}