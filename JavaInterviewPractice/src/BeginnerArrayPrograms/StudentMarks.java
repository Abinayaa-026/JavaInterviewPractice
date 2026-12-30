package BeginnerArrayPrograms;

import java.util.Arrays;
import java.util.Scanner;

public class StudentMarks {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of subjects.");
            sc.close();
            return;
        }

        int[] marks = new int[n];

        int total = 0;

        // Get subject marks
        for (int i = 0; i < n; i++) {

            System.out.print("Enter mark for subject "
                    + (i + 1) + ": ");

            marks[i] = sc.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid mark. Enter 0 to 100.");
                sc.close();
                return;
            }

            total = total + marks[i];
        }

        // Calculate average
        double average = (double) total / n;

        // Display marks
        System.out.println("\nStudent Marks: "
                + Arrays.toString(marks));

        System.out.println("Total Marks: " + total);

        System.out.println("Average: " + average);

        // Check result
        boolean pass = true;

        for (int i = 0; i < n; i++) {

            if (marks[i] < 35) {
                pass = false;
                break;
            }
        }

        if (pass) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

        sc.close();
    }
}