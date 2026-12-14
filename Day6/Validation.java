


import java.util.Scanner;

public class Validation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rollNo;
        int marks;

        do {
            System.out.print("Enter positive roll number: ");
            rollNo = sc.nextInt();

            if (rollNo <= 0) {
                System.out.println("Invalid roll number! Try again.");
            }

        } while (rollNo <= 0);

        do {
            System.out.print("Enter marks (0-100): ");
            marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Try again.");
            }

        } while (marks < 0 || marks > 100);

        System.out.println("\nStudent Details");
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Marks: " + marks);

        sc.close();
    }
}
