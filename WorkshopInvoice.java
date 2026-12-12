import java.util.Scanner;


public class WorkshopInvoice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            //Take inputs 
            System.out.print("\nEnter participant name (or type EXIT to stop): ");
            String name = sc.nextLine().trim();

            if (name.equalsIgnoreCase("exit")) {
                System.out.println("Thank you!");
                break;
            }
            if (name.isEmpty()) {
                System.out.println("Error: Name cannot be blank.");
                continue;
            }

            System.out.print("Enter seat count (1-20): ");
            int seats = Integer.parseInt(sc.nextLine());
            if (seats < 1 || seats > 20) {
                System.out.println("Error: Seats must be between 1 and 20.");
                continue;
            }

            System.out.print("Enter category (1 = Student, 2 = Professional): ");
            int category = Integer.parseInt(sc.nextLine());
            if (category != 1 && category != 2) {
                System.out.println("Error: Invalid category.");
                continue;
            }

            System.out.print("Early-bird? (Y/N): ");
            String earlyBird = sc.nextLine().trim().toUpperCase();
            if (!earlyBird.equals("Y") && !earlyBird.equals("N")) {
                System.out.println("Error: Enter Y or N only.");
                continue;
            }

            //Calculations
            double price;
            String categoryName;
            if (category == 1) {
                price = 1200;
                categoryName = "Student";
            } else {
                price = 2000;
                categoryName = "Professional";
            }

            double subtotal = price * seats;

            double earlyBirdDiscount = 0;
            if (earlyBird.equals("Y")) {
                earlyBirdDiscount = subtotal * 0.10;
            }
            double afterEarlyBird = subtotal - earlyBirdDiscount;

            double groupDiscount = 0;
            if (seats >= 5) {
                groupDiscount = afterEarlyBird * 0.05;
            }
            double taxable = afterEarlyBird - groupDiscount;

            double gst = taxable * 0.18;
            double finalAmount = taxable + gst;

            //  Print invoice 
            System.out.println("\n------- INVOICE -------");
            System.out.println("Participant    : " + name);
            System.out.println("Category       : " + categoryName);
            System.out.println("Seats          : " + seats);
            System.out.println("Subtotal       : Rs. " + subtotal);
            System.out.println("Early-bird disc: Rs. " + earlyBirdDiscount);
            System.out.println("Group discount : Rs. " + groupDiscount);
            System.out.println("Taxable amount : Rs. " + taxable);
            System.out.println("GST (18%)      : Rs. " + gst);
            System.out.println("FINAL PAYABLE  : Rs. " + finalAmount);
            System.out.println("-----------------------");
        }
        sc.close();
    }
} 