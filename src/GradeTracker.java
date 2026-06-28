
import java.util.ArrayList;
import java.util.Scanner;

public class GradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("=== Student Grade Tracker ===");
        while (true) {
            System.out.print("Enter student name (or 'done' to finish): ");
            String name = sc.nextLine();
            if (name.equalsIgnoreCase("done")) break;

            Student s = new Student(name);
            while (true) {
                System.out.print("Enter grade for " + name + " (or -1 to stop): ");
                int grade = sc.nextInt();
                if (grade == -1) break;
                s.addGrade(grade);
            }
            sc.nextLine(); // consume newline
            students.add(s);
        }

        System.out.println("\n=== Summary Report ===");
        for (Student s : students) {
            s.displayReport();
        }

        sc.close();
        System.out.println("Program finished. Goodbye!");
    }
}
