import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Student Grade Calculator ---");
        System.out.print("Enter the total number of subjects: ");
        int numSubjects = scanner.nextInt();

        int totalMarks = 0;

        // Har subject ke marks input lena
        for (int i = 1; i <= numSubjects; i++) {
            System.out.print("Enter marks obtained in subject " + i + " (out of 100): ");
            int marks = scanner.nextInt();

            // Validation: Marks 0 se 100 ke beech hone chahiye
            while (marks < 0 || marks > 100) {
                System.out.print("Invalid marks! Please enter again (0-100): ");
                marks = scanner.nextInt();
            }
            totalMarks += marks;
        }

        // Average Percentage calculation
        double averagePercentage = (double) totalMarks / numSubjects;

        // Grade calculation based on percentage
        char grade;
        if (averagePercentage >= 90) {
            grade = 'A';
        } else if (averagePercentage >= 80) {
            grade = 'B';
        } else if (averagePercentage >= 70) {
            grade = 'C';
        } else if (averagePercentage >= 60) {
            grade = 'D';
        } else if (averagePercentage >= 35) {
            grade = 'E';
        } else {
            grade = 'F'; // Fail
        }

        // Results display karna
        System.out.println("\n--- Final Results ---");
        System.out.println("Total Marks Obtained: " + totalMarks + " / " + (numSubjects * 100));
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade Assigned: " + grade);

        scanner.close();
    }
}