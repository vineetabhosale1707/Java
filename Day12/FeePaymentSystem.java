import java.util.Scanner;

// Custom Exception
class InvalidPaymentException extends Exception {
    public InvalidPaymentException(String message) {
        super(message);
    }
}

public class FeePaymentSystem {

    static Scanner sc = new Scanner(System.in);

    // Method 1: Input Validation
    static double readPositiveNumber(String message) {
        while (true) {
            System.out.print(message);

            try {
                double value = Double.parseDouble(sc.nextLine());

                if (value <= 0) {
                    System.out.println("Error: Value must be greater than zero.");
                } else {
                    return value;
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a numeric value.");
            }
        }
    }

    // Validate payment according to business rules
    static void validatePayment(double amount, double balance)
            throws InvalidPaymentException {

        if (amount <= 0) {
            throw new InvalidPaymentException(
                    "Payment must be greater than zero.");
        }

        if (amount > balance) {
            throw new InvalidPaymentException(
                    "Payment cannot exceed outstanding fee.");
        }
    }

    // Method 2: Payment Calculation
    static double calculateBalance(double fee, double totalPaid) {
        return fee - totalPaid;
    }

    static String calculateStatus(double fee, double totalPaid) {
        if (totalPaid == 0) {
            return "Pending";
        } else if (totalPaid >= fee) {
            return "Paid";
        } else {
            return "Partially Paid";
        }
    }

    // Method 3: Receipt Display
    static void displayReceipt(String id, String name,
                               double fee, double totalPaid) {

        double balance = calculateBalance(fee, totalPaid);
        String status = calculateStatus(fee, totalPaid);

        System.out.println("\n------ FEE RECEIPT ------");
        System.out.println("Student ID   : " + id);
        System.out.println("Student Name : " + name);
        System.out.println("Course Fee   : " + fee);
        System.out.println("Total Paid   : " + totalPaid);
        System.out.println("Balance      : " + balance);
        System.out.println("Status       : " + status);
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {

        System.out.print("Enter Student ID: ");
        String id = sc.nextLine();

        while (id.trim().isEmpty()) {
            System.out.print("ID cannot be empty. Enter again: ");
            id = sc.nextLine();
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        while (name.trim().isEmpty()) {
            System.out.print("Name cannot be empty. Enter again: ");
            name = sc.nextLine();
        }

        double fee = readPositiveNumber("Enter Course Fee: ");

        double totalPaid = 0;

        while (totalPaid < fee) {

            double balance = calculateBalance(fee, totalPaid);

            double amount = readPositiveNumber(
                    "Enter installment amount: ");

            try {
                validatePayment(amount, balance);

                totalPaid += amount;

                displayReceipt(id, name, fee, totalPaid);

            } catch (InvalidPaymentException e) {
                System.out.println("Payment Error: " + e.getMessage());
                System.out.println("Please try again.");
            }

            if (totalPaid < fee) {
                System.out.print("Do you want to pay another installment? (Y/N): ");
                String choice = sc.nextLine();

                if (choice.equalsIgnoreCase("N")) {
                    displayReceipt(id, name, fee, totalPaid);
                    break;
                }
            }
        }

        System.out.println("Thank you!");
        sc.close();
    }
}
