class Calculator {
    double add(double a, double b) {
        return a + b;
    }

    double subtract(double a, double b) {
        return a - b;
    }

    double multiply(double a, double b) {
        return a * b;
    }

    double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }
}

public class calcii {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Addition: " + calc.add(20, 4));
        System.out.println("Subtraction: " + calc.subtract(20, 4));
        System.out.println("Multiplication: " + calc.multiply(20, 4));
        System.out.println("Division: " + calc.divide(20, 4));

        try {
            System.out.println("Division: " + calc.divide(20, 0));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}