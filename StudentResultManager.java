import java.util.Scanner;

public class StudentResultManager {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Student Result Manager ===");
        System.out.print("Enter student name: ");
        String name = input.nextLine();

        double total = 0;
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter marks for subject " + i + " (0-100): ");
            double marks = input.nextDouble();
            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks. Enter a value from 0 to 100.");
                input.close();
                return;
            }
            total += marks;
        }

        double average = total / 3.0;
        String grade = average >= 90 ? "A" :
                       average >= 80 ? "B" :
                       average >= 70 ? "C" :
                       average >= 60 ? "D" : "F";

        System.out.println("\n--- Result ---");
        System.out.println("Student: " + name);
        System.out.printf("Total: %.2f / 300%n", total);
        System.out.printf("Average: %.2f%%%n", average);
        System.out.println("Grade: " + grade);
        System.out.println("Status: " + (average >= 40 ? "Pass" : "Fail"));
        input.close();
    }
}
