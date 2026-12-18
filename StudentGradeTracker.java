
import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> marks = new ArrayList<>();

        System.out.println("================================");
        System.out.println("     STUDENT GRADE TRACKER");
        System.out.println("================================");

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0) {
            System.out.println("Please enter a valid number of students.");
            sc.close();
            return;
        }

        // Input student details
        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            int mark;

            // Validate marks
            while (true) {
                System.out.print("Enter marks (0-100): ");

                if (sc.hasNextInt()) {
                    mark = sc.nextInt();
                    sc.nextLine();

                    if (mark >= 0 && mark <= 100) {
                        break;
                    }
                } else {
                    sc.nextLine();
                }

                System.out.println("Invalid marks! Enter between 0 and 100.");
            }

            names.add(name);
            marks.add(mark);
        }

        // Calculate total, highest and lowest
        int total = 0;
        int highest = marks.get(0);
        int lowest = marks.get(0);

        for (int mark : marks) {

            total += mark;

            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }
        }

        double average = (double) total / n;

        // Display student report
        System.out.println("\n================================");
        System.out.println("       STUDENT REPORT");
        System.out.println("================================");

        System.out.printf("%-20s %-10s %-10s%n",
                "Student Name", "Marks", "Grade");

        System.out.println("--------------------------------");

        for (int i = 0; i < n; i++) {

            int mark = marks.get(i);
            String grade;

            if (mark >= 90) {
                grade = "A+";
            } else if (mark >= 80) {
                grade = "A";
            } else if (mark >= 70) {
                grade = "B";
            } else if (mark >= 60) {
                grade = "C";
            } else if (mark >= 40) {
                grade = "D";
            } else {
                grade = "Fail";
            }

            System.out.printf("%-20s %-10d %-10s%n",
                    names.get(i), mark, grade);
        }

        System.out.println("--------------------------------");

        System.out.println("Total Marks: " + total);
        System.out.printf("Average Marks: %.2f%n", average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);

        System.out.println("================================");
        System.out.println("   Thank you for using the app!");
        System.out.println("================================");

        sc.close();
    }
}
