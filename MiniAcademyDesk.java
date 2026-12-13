import java.util.Scanner;

public class MiniAcademyDesk {

    static final int MAX = 20;
    static String[] names = new String[MAX];
    static String[] courses = new String[MAX];
    static int count = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = readChoice();
            switch (choice) {
                case 1: addStudent(); break;
                case 2: listStudents(); break;
                case 3: searchStudent(); break;
                case 4: System.out.println("Total students: " + count); break;
                case 5: System.out.println("Exiting. Goodbye!"); break;
                case 6: updateCourse(); break;   // Extension
                case 7: deleteStudent(); break;  // Extension
                default: System.out.println("Invalid choice. Enter 1-7.");
            }
        } while (choice != 5);
    }

  
    static void showMenu() {
        System.out.println("\n===== Mini Academy Student Desk =====");
        System.out.println("1. Add");
        System.out.println("2. List");
        System.out.println("3. Search by name");
        System.out.println("4. Count");
        System.out.println("5. Exit");
        System.out.println("6. Update course   (extension)");
        System.out.println("7. Delete student  (extension)");
        System.out.print("Enter choice: ");
    }

    static int readChoice() {
        String line = sc.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void addStudent() {
        if (count == MAX) {
            System.out.println("List is full (max " + MAX + " students).");
            return;
        }
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be blank.");
            return;
        }
        if (findIndex(name) != -1) {
            System.out.println("Duplicate name. Student already exists.");
            return;
        }
        System.out.print("Enter course name: ");
        String course = sc.nextLine().trim();
        if (course.isEmpty()) {
            System.out.println("Course name cannot be blank.");
            return;
        }
        names[count] = name;
        courses[count] = course;
        count++;
        System.out.println("Student added successfully.");
    }

  
    static void listStudents() {
        if (count == 0) {
            System.out.println("The list is empty.");
            return;
        }
        System.out.printf("%-5s %-20s %-20s%n", "S.No", "Student Name", "Course");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-5d %-20s %-20s%n", (i + 1), names[i], courses[i]);
        }
    }

   
    static void searchStudent() {
        if (count == 0) {
            System.out.println("The list is empty. Nothing to search.");
            return;
        }
        System.out.print("Enter name to search: ");
        String name = sc.nextLine().trim();
        int idx = findIndex(name);
        if (idx == -1) {
            System.out.println("No match found.");
        } else {
            System.out.println(names[idx] + " is enrolled in: " + courses[idx]);
        }
    }

    
    static void updateCourse() {
        if (count == 0) {
            System.out.println("The list is empty.");
            return;
        }
        System.out.print("Enter student name: ");
        int idx = findIndex(sc.nextLine().trim());
        if (idx == -1) {
            System.out.println("No match found.");
            return;
        }
        System.out.print("Enter new course name: ");
        String course = sc.nextLine().trim();
        if (course.isEmpty()) {
            System.out.println("Course name cannot be blank.");
            return;
        }
        courses[idx] = course;
        System.out.println("Course updated.");
    }

    static void deleteStudent() {
        if (count == 0) {
            System.out.println("The list is empty.");
            return;
        }
        System.out.print("Enter student name to delete: ");
        int idx = findIndex(sc.nextLine().trim());
        if (idx == -1) {
            System.out.println("No match found.");
            return;
        }
        for (int i = idx; i < count - 1; i++) {
            names[i] = names[i + 1];
            courses[i] = courses[i + 1];
        }
        names[count - 1] = null;
        courses[count - 1] = null;
        count--;
        System.out.println("Student deleted.");
    }

    static int findIndex(String name) {
        for (int i = 0; i < count; i++) {
            if (names[i].equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }
}