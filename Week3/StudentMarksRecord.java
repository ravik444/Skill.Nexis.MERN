import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class StudentMarksRecord {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> marksList = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Number of students must be positive.");
            sc.close();
            return;
        }

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter marks of student " + i + ": ");
            int marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks. Enter marks between 0 and 100.");
                i--;
            } else {
                marksList.add(marks);
            }
        }

        int highest = Collections.max(marksList);
        int lowest = Collections.min(marksList);

        System.out.println("\nStudent Marks: " + marksList);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);

        sc.close();
    }
}
