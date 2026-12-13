// Stretch: common interface for trainer payment calculation
interface Payable {
    double calculatePayment();
}

// Base class
class Person {
    private String name;
    private String email;
    private String phone;

    public Person(String name, String email, String phone) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be blank.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be blank.");
        }
        this.name = name.trim();
        this.email = email.trim();
        this.phone = phone;
    }

    public String getName()  { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    public void displayDetails() {
        System.out.println("Name  : " + name);
        System.out.println("Email : " + email);
        System.out.println("Phone : " + phone);
    }

    // Stretch: formatted profile summary
    public String getProfileSummary() {
        return name + " <" + email + ">";
    }
}

class Student extends Person {
    private int studentId;
    private String enrolledCourse;

    public Student(String name, String email, String phone,
                   int studentId, String enrolledCourse) {
        super(name, email, phone);
        this.studentId = studentId;
        this.enrolledCourse = enrolledCourse;
    }

    public int getStudentId()         { return studentId; }
    public String getEnrolledCourse() { return enrolledCourse; }

    @Override
    public void displayDetails() {
        System.out.println("--- Student Details ---");
        System.out.println("Student ID : " + studentId);
        super.displayDetails();
        System.out.println("Course     : " + enrolledCourse);
    }

    @Override
    public String getProfileSummary() {
        return "Student #" + studentId + " | " + super.getProfileSummary()
                + " | Course: " + enrolledCourse;
    }
}

class Trainer extends Person implements Payable {
    private int trainerId;
    private String specialization;
    private double hourlyRate;
    private int hoursWorked;

    public Trainer(String name, String email, String phone,
                   int trainerId, String specialization,
                   double hourlyRate, int hoursWorked) {
        super(name, email, phone);
        this.trainerId = trainerId;
        this.specialization = specialization;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public int getTrainerId()          { return trainerId; }
    public String getSpecialization()  { return specialization; }

    @Override
    public double calculatePayment() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Trainer Details ---");
        System.out.println("Trainer ID     : " + trainerId);
        super.displayDetails();
        System.out.println("Specialization : " + specialization);
        System.out.printf("Payment        : %.2f (%d hrs x %.2f)%n",
                calculatePayment(), hoursWorked, hourlyRate);
    }

    @Override
    public String getProfileSummary() {
        return "Trainer #" + trainerId + " | " + super.getProfileSummary()
                + " | Specialization: " + specialization;
    }
}

public class AcademyPeople {
    public static void main(String[] args) {
        // Valid students
        try {
            Student s1 = new Student("Asha Verma", "asha@academy.com", "9876543210",
                    101, "Java Full Stack");
            Student s2 = new Student("Ravi Kumar", "ravi@academy.com", "9123456780",
                    102, "Python");
            s1.displayDetails();
            System.out.println();
            s2.displayDetails();
            System.out.println();
            System.out.println(s1.getProfileSummary());
            System.out.println();
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid student data: " + e.getMessage());
        }

        // Valid trainers
        try {
            Trainer t1 = new Trainer("Meena Iyer", "meena@academy.com", "9988776655",
                    501, "Java", 800.0, 40);
            Trainer t2 = new Trainer("Karan Shah", "karan@academy.com", "9090909090",
                    502, "Databases", 750.0, 35);
            t1.displayDetails();
            System.out.println();
            t2.displayDetails();
            System.out.println();
            System.out.println(t1.getProfileSummary());
            System.out.println();
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid trainer data: " + e.getMessage());
        }

        // Invalid data demonstrations
        try {
            new Student("", "x@academy.com", "1111111111", 103, "SQL");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid student data: " + e.getMessage());
        }

        try {
            new Trainer("Neha Roy", "   ", "2222222222", 503, "Web", 700.0, 20);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid trainer data: " + e.getMessage());
        }
    }
}
