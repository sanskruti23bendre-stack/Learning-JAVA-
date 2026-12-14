import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Student model
class Student {
    private final int id;
    private final String name;
    private final String email;
    private final String course;

    public Student(int id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }

    public int getId()        { return id; }
    public String getName()   { return name; }
    public String getEmail()  { return email; }
    public String getCourse() { return course; }

    // Simple comma-separated line: id,name,email,course
    public String toFileLine() {
        return id + "," + name + "," + email + "," + course;
    }

    // Returns null if the line is malformed
    public static Student fromFileLine(String line) {
        String[] parts = line.split(",", -1);
        if (parts.length != 4) {
            return null;
        }
        try {
            int id = Integer.parseInt(parts[0].trim());
            return new Student(id, parts[1].trim(), parts[2].trim(), parts[3].trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    @Override
    public String toString() {
        return String.format("%-6d %-18s %-26s %s", id, name, email, course);
    }
}

public class StudentFileManager {

    private static final String FILE_NAME = "students.txt";
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("===== Student Record File Manager =====");

        // Read the file at startup
        try {
            int existing = readAllRecords().size();
            System.out.println(existing == 0
                    ? "No saved records found. Starting fresh."
                    : existing + " saved record(s) loaded from " + FILE_NAME + ".");
        } catch (IOException e) {
            System.out.println("Could not read " + FILE_NAME + ": " + e.getMessage());
        }

        int choice;
        do {
            showMenu();
            choice = readInt();
            switch (choice) {
                case 1: addRecord(); break;
                case 2: viewAllRecords(); break;
                case 3: searchById(); break;
                case 4: System.out.println("Exiting. Goodbye!"); break;
                default: System.out.println("Invalid choice. Enter a number from 1 to 4.");
            }
        } while (choice != 4);
    }

    private static void showMenu() {
        System.out.println("\n1. Add record");
        System.out.println("2. View all records");
        System.out.println("3. Search by ID");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    // ---------- Add (append) ----------
    private static void addRecord() {
        System.out.print("Enter student ID: ");
        int id = readInt();
        if (id <= 0) {
            System.out.println("Invalid ID. Please enter a positive whole number.");
            return;
        }

        String name = readField("Enter name: ", "Name");
        if (name == null) return;
        String email = readField("Enter email: ", "Email");
        if (email == null) return;
        String course = readField("Enter course: ", "Course");
        if (course == null) return;

        try {
            for (Student s : readAllRecords()) {
                if (s.getId() == id) {
                    System.out.println("A record with ID " + id + " already exists.");
                    return;
                }
            }
            appendRecord(new Student(id, name, email, course));
            System.out.println("Record saved to " + FILE_NAME + ".");
        } catch (IOException e) {
            System.out.println("Could not save the record: " + e.getMessage());
        }
    }

    // ---------- View ----------
    private static void viewAllRecords() {
        try {
            List<Student> list = readAllRecords();
            if (list.isEmpty()) {
                System.out.println("No records found.");
                return;
            }
            System.out.printf("%-6s %-18s %-26s %s%n", "ID", "Name", "Email", "Course");
            for (Student s : list) {
                System.out.println(s);
            }
        } catch (IOException e) {
            System.out.println("Could not read " + FILE_NAME + ": " + e.getMessage());
        }
    }

    // ---------- Search ----------
    private static void searchById() {
        System.out.print("Enter student ID to search: ");
        int id = readInt();
        if (id <= 0) {
            System.out.println("Invalid ID. Please enter a positive whole number.");
            return;
        }
        try {
            List<Student> list = readAllRecords();
            if (list.isEmpty()) {
                System.out.println("No records found.");
                return;
            }
            for (Student s : list) {
                if (s.getId() == id) {
                    System.out.println(s);
                    return;
                }
            }
            System.out.println("No student found with ID " + id + ".");
        } catch (IOException e) {
            System.out.println("Could not read " + FILE_NAME + ": " + e.getMessage());
        }
    }

    // ---------- File handling ----------
    // Appends one line; the 'true' flag means append, not overwrite
    private static void appendRecord(Student s) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME, true))) {
            out.println(s.toFileLine());
        }
    }

    // A missing file is not an error: it simply means no records yet
    private static List<Student> readAllRecords() throws IOException {
        List<Student> list = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return list;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Student s = Student.fromFileLine(line);
                if (s == null) {
                    System.out.println("Skipping malformed line: " + line);
                } else {
                    list.add(s);
                }
            }
        }
        return list;
    }

    // ---------- Input helpers ----------
    private static int readInt() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Rejects blank values and commas (they would break the file format)
    private static String readField(String prompt, String label) {
        System.out.print(prompt);
        String value = sc.nextLine().trim();
        if (value.isEmpty()) {
            System.out.println(label + " cannot be blank.");
            return null;
        }
        if (value.contains(",")) {
            System.out.println(label + " cannot contain a comma in this simple file format.");
            return null;
        }
        return value;
    }
}
