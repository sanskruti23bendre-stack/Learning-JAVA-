import java.util.Scanner;

public class trainer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter the name or exit");
            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("exit")) {
                System.out.println("Thank you!");
                break;
            }
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty.");
                continue;
            }

            System.out.println("Enter base salary");
            double salary = Double.parseDouble(scanner.nextLine().trim());
            if (salary < 0) {
                System.out.println("Invalid salary.");
                continue;
            }

            System.out.println("Enter working days");
            int workingDays = Integer.parseInt(scanner.nextLine().trim());
            if (workingDays <= 0 || workingDays > 31) {
                System.out.println("Working days must be between 1 and 31.");
                continue;
            }

            System.out.println("Enter days present");
            int daysPresent = Integer.parseInt(scanner.nextLine().trim());
            if (daysPresent < 0 || daysPresent > workingDays) {
                System.out.println("Invalid days present.");
                continue;
            }

            System.out.println("Enter paid leaves");
            int paidLeaves = Integer.parseInt(scanner.nextLine().trim());
            if (paidLeaves < 0 || daysPresent + paidLeaves > workingDays) {
                System.out.println("Invalid paid leaves.");
                continue;
            }

            int payableDays = daysPresent + paidLeaves;
            double dailyRate = salary / workingDays;
            double grossSalary = dailyRate * payableDays;
            double attendance = daysPresent * 100.0 / workingDays;
            double deduction = 0;

            if (attendance < 75) {
                deduction = grossSalary * 0.02;
            }

            System.out.println("Name: " + name);
            System.out.println("Payable days: " + payableDays);
            System.out.printf("Daily rate: %.2f%n", dailyRate);
            System.out.printf("Attendance: %.2f%%%n", attendance);
            System.out.printf("Gross salary: %.2f%n", grossSalary);
            System.out.printf("Deduction: %.2f%n", deduction);
            System.out.printf("Salary after deduction: %.2f%n", grossSalary - deduction);
        }
        scanner.close();
    }
}
