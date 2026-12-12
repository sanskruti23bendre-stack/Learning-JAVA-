import java.util.Scanner;

public class ResultAnalysis {

    static Scanner sc = new Scanner(System.in);

    // Method 1: total of all marks
    static int getTotal(int[] marks) {
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }
        return total;
    }

    // Method 2: average
    static double getAverage(int total, int count) {
        return (double) total / count;
    }

    // Method 3: pass check (every mark must be at least 35)
    static boolean isPass(int[] marks) {
        for (int i = 0; i < marks.length; i++) {
            if (marks[i] < 35) {
                return false;
            }
        }
        return true;
    }

    // Method 4: grade
    static String getGrade(boolean pass, double average) {
        if (!pass) {
            return "F";
        }
        if (average >= 85) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 55) {
            return "C";
        } else {
            return "D";
        }
    }

    // Method 5: index of highest mark
    static int getHighestIndex(int[] marks) {
        int index = 0;
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > marks[index]) {
                index = i;
            }
        }
        return index;
    }

    // Method 6: index of lowest mark
    static int getLowestIndex(int[] marks) {
        int index = 0;
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] < marks[index]) {
                index = i;
            }
        }
        return index;
    }

    // Method 7: read one mark and keep asking until it is between 0 and 100
    static int readMark(String subject) {
        while (true) {
            System.out.print("Enter marks for " + subject + " (0-100): ");
            int mark = Integer.parseInt(sc.nextLine().trim());
            if (mark >= 0 && mark <= 100) {
                return mark;
            }
            System.out.println("Error: Mark must be between 0 and 100. Try again.");
        }
    }

    public static void main(String[] args) {
        String[] subjects = {"Java", "Database", "Web Technology",
                             "Computer Networks", "Software Testing"};

        double classTotal = 0;     // sum of all student averages
        int studentCount = 0;

        // Extension: process up to 10 students
        while (studentCount < 10) {
            System.out.print("\nEnter student name (or type EXIT to stop): ");
            String name = sc.nextLine().trim();

            if (name.equalsIgnoreCase("exit")) {
                break;
            }
            if (name.isEmpty()) {
                System.out.println("Error: Name cannot be blank.");
                continue;
            }

            // Array to store the 5 marks
            int[] marks = new int[5];
            for (int i = 0; i < 5; i++) {
                marks[i] = readMark(subjects[i]);
            }

            // Use the methods
            int total = getTotal(marks);
            double average = getAverage(total, marks.length);
            boolean pass = isPass(marks);
            String grade = getGrade(pass, average);
            int high = getHighestIndex(marks);
            int low = getLowestIndex(marks);

            // Print result
            System.out.println("\n------- RESULT -------");
            System.out.println("Student  : " + name);
            System.out.println("Total    : " + total + " / 500");
            System.out.println("Average  : " + average);
            if (pass) {
                System.out.println("Status   : PASS");
            } else {
                System.out.println("Status   : FAIL");
            }
            System.out.println("Grade    : " + grade);
            System.out.println("Highest  : " + marks[high] + " (" + subjects[high] + ")");
            System.out.println("Lowest   : " + marks[low] + " (" + subjects[low] + ")");
            System.out.println("----------------------");

            classTotal = classTotal + average;
            studentCount++;
        }

        if (studentCount > 0) {
            System.out.println("\nStudents processed : " + studentCount);
            System.out.println("Class average      : " + (classTotal / studentCount));
        }
        System.out.println("Thank you!");
        sc.close();
    }
}