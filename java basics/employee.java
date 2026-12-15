public class employee {
    int employeeId;
    String name;
    double salary;

    employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("ID: " + employeeId + ", Name: " + name + ", Salary: " + salary);
    }
    public static void main(String[] args) {
        employee e1 = new employee(1, "sanskruti", 55000.0);
        employee e2 = new employee(2, "anuja", 72000.0);

        e1.displayDetails();
        e2.displayDetails();
    }
}