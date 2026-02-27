import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<Course> courses = new ArrayList<>();

        System.out.print("Enter number of courses: ");
        int n = input.nextInt();
        input.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.println("\nCourse " + (i + 1));

            System.out.print("Enter course name: ");
            String name = input.nextLine();

            System.out.print("Enter credit hours: ");
            int hours = input.nextInt();
            input.nextLine();

            System.out.print("Enter grade (A+, A, B+, ...): ");
            String grade = input.nextLine();

            Course c = new Course(name, hours, grade);
            courses.add(c);
        }

        double totalPoints = 0;
        int totalHours = 0;

        for (Course c : courses) {
            totalPoints += c.calculatePoints();
            totalHours += c.creditHours;
        }

        double gpa = totalPoints / totalHours;

        System.out.println("\nTotal Credit Hours: " + totalHours);
        System.out.println("Total Points: " + totalPoints);
        System.out.printf("Your GPA %.2f%n " , gpa);
    }
}
