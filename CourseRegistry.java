import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class CourseRegistry {

    // Simple Student model
    static class Student {
        private final int studentId;
        private final String name;
        private final String email;
        private final String course;

        Student(int studentId, String name, String email, String course) {
            this.studentId = studentId;
            this.name = name;
            this.email = email;
            this.course = course;
        }

        int getStudentId() { return studentId; }
        String getName()   { return name; }
        String getEmail()  { return email; }
        String getCourse() { return course; }

        @Override
        public String toString() {
            return String.format("ID: %-6d Name: %-15s Email: %-25s Course: %s",
                    studentId, name, email, course);
        }
    }

    // Collections
    private static final List<Student> students = new ArrayList<>();          // insertion order
    private static final Set<String> emails = new HashSet<>();                // no duplicate emails
    private static final Map<Integer, Student> idMap = new HashMap<>();       // fast lookup by ID
    private static final Map<String, Integer> courseCount = new HashMap<>();  // stretch: course-wise count

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = readInt();
            switch (choice) {
                case 1: addStudent(); break;
                case 2: listStudents(); break;
                case 3: searchById(); break;
                case 4: System.out.println("Total students: " + students.size()); break;
                case 5: showCourseCounts(); break;
                case 6: System.out.println("Exiting registry. Goodbye!"); break;
                default: System.out.println("Invalid choice. Enter a number from 1 to 6.");
            }
        } while (choice != 6);
    }

    static void showMenu() {
        System.out.println("\n===== Course Enrolment Registry =====");
        System.out.println("1. Add student");
        System.out.println("2. List all students");
        System.out.println("3. Search by ID");
        System.out.println("4. Show total count");
        System.out.println("5. Course-wise count");
        System.out.println("6. Exit");
        System.out.print("Enter choice: ");
    }

    static int readInt() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void addStudent() {
        System.out.print("Enter student ID: ");
        int id = readInt();
        if (id < 0) {
            System.out.println("Invalid ID. Please enter a positive number.");
            return;
        }
        if (idMap.containsKey(id)) {
            System.out.println("Rejected: a student with ID " + id + " already exists.");
            return;
        }

        System.out.print("Enter name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be blank.");
            return;
        }

        System.out.print("Enter email: ");
        String email = sc.nextLine().trim();
        if (email.isEmpty()) {
            System.out.println("Email cannot be blank.");
            return;
        }
        if (emails.contains(email.toLowerCase())) {
            System.out.println("Rejected: email " + email + " is already registered.");
            return;
        }

        System.out.print("Enter course: ");
        String course = sc.nextLine().trim();
        if (course.isEmpty()) {
            System.out.println("Course cannot be blank.");
            return;
        }

        Student s = new Student(id, name, email, course);
        students.add(s);
        emails.add(email.toLowerCase());
        idMap.put(id, s);
        courseCount.merge(course.toLowerCase(), 1, Integer::sum);
        System.out.println("Student added successfully.");
    }

    static void listStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    static void searchById() {
        System.out.print("Enter student ID to search: ");
        int id = readInt();
        Student s = idMap.get(id);
        if (s == null) {
            System.out.println("No student found with ID " + id + ".");
        } else {
            System.out.println(s);
        }
    }

    static void showCourseCounts() {
        if (courseCount.isEmpty()) {
            System.out.println("No enrolments yet.");
            return;
        }
        for (Map.Entry<String, Integer> e : courseCount.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue());
        }
    }
}