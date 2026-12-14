import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Custom exception for business-rule violations
class InvalidPaymentException extends Exception {
    public InvalidPaymentException(String message) {
        super(message);
    }
}

public class FeeDesk {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("===== Academy Fee Desk =====");

        int studentId = readStudentId();
        String studentName = readStudentName();
        BigDecimal courseFee = readCourseFee();

        BigDecimal totalPaid = BigDecimal.ZERO;
        List<BigDecimal> installments = new ArrayList<>();

        // Stretch: multiple installments until fully paid or the user stops
        while (totalPaid.compareTo(courseFee) < 0) {
            BigDecimal outstanding = courseFee.subtract(totalPaid);
            System.out.println("\nOutstanding fee: " + outstanding);
            System.out.print("Enter amount paid (or q to stop): ");
            String input = sc.nextLine().trim();

            if (input.equalsIgnoreCase("q")) {
                break;
            }

            try {
                BigDecimal amount = parseAmount(input);
                validatePayment(amount, outstanding);
                totalPaid = totalPaid.add(amount);
                installments.add(amount);
                displayReceipt(studentId, studentName, courseFee, amount,
                        totalPaid, installments.size());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: please enter a numeric amount.");
            } catch (InvalidPaymentException e) {
                System.out.println("Payment rejected: " + e.getMessage());
            }
        }

        // Final summary
        System.out.println("\n===== Final Summary =====");
        System.out.println("Student        : " + studentName + " (ID " + studentId + ")");
        System.out.println("Installments   : " + installments.size() + " " + installments);
        System.out.println("Total paid     : " + totalPaid);
        System.out.println("Balance        : " + calculateBalance(courseFee, totalPaid));
        System.out.println("Status         : " + getStatus(courseFee, totalPaid));
        System.out.println("Thank you!");
    }

    // ---------- Input validation ----------
    private static int readStudentId() {
        while (true) {
            System.out.print("Enter student ID: ");
            String input = sc.nextLine().trim();
            try {
                int id = Integer.parseInt(input);
                if (id <= 0) {
                    System.out.println("Student ID must be a positive number.");
                    continue;
                }
                return id;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: student ID must be a whole number.");
            }
        }
    }

    private static String readStudentName() {
        while (true) {
            System.out.print("Enter student name: ");
            String name = sc.nextLine().trim();
            if (!name.isEmpty()) {
                return name;
            }
            System.out.println("Student name cannot be blank.");
        }
    }

    private static BigDecimal readCourseFee() {
        while (true) {
            System.out.print("Enter course fee: ");
            String input = sc.nextLine().trim();
            try {
                BigDecimal fee = parseAmount(input);
                if (fee.signum() <= 0) {
                    throw new InvalidPaymentException("Course fee must be greater than zero.");
                }
                return fee;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: please enter a numeric fee.");
            } catch (InvalidPaymentException e) {
                System.out.println("Rejected: " + e.getMessage());
            }
        }
    }

    // Throws NumberFormatException for non-numeric text
    private static BigDecimal parseAmount(String input) {
        return new BigDecimal(input).setScale(2, RoundingMode.HALF_UP);
    }

    // Business rules: no negative, no zero, no overpayment
    private static void validatePayment(BigDecimal amount, BigDecimal outstanding)
            throws InvalidPaymentException {
        if (amount.signum() < 0) {
            throw new InvalidPaymentException("Payment cannot be negative.");
        }
        if (amount.signum() == 0) {
            throw new InvalidPaymentException("Payment must be greater than zero.");
        }
        if (amount.compareTo(outstanding) > 0) {
            throw new InvalidPaymentException("Payment " + amount
                    + " exceeds the outstanding fee of " + outstanding + ".");
        }
    }

    // ---------- Payment calculation ----------
    private static BigDecimal calculateBalance(BigDecimal courseFee, BigDecimal totalPaid) {
        return courseFee.subtract(totalPaid);
    }

    private static String getStatus(BigDecimal courseFee, BigDecimal totalPaid) {
        if (totalPaid.compareTo(courseFee) >= 0) {
            return "Paid";
        } else if (totalPaid.signum() > 0) {
            return "Partially Paid";
        }
        return "Pending";
    }

    // ---------- Receipt display ----------
    private static void displayReceipt(int studentId, String name, BigDecimal courseFee,
                                       BigDecimal amount, BigDecimal totalPaid, int installmentNo) {
        System.out.println("\n--------- RECEIPT ---------");
        System.out.println("Student ID     : " + studentId);
        System.out.println("Student Name   : " + name);
        System.out.println("Course Fee     : " + courseFee);
        System.out.println("Installment #  : " + installmentNo);
        System.out.println("Amount Paid    : " + amount);
        System.out.println("Total Paid     : " + totalPaid);
        System.out.println("Balance        : " + calculateBalance(courseFee, totalPaid));
        System.out.println("Status         : " + getStatus(courseFee, totalPaid));
        System.out.println("---------------------------");
    }
}
