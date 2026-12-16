class Rectangle {
    double length;
    double breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    double area() {
        return length * breadth;
    }

    double perimeter() {
        return 2 * (length + breadth);
    }
}

public class rectanglee {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(10, 5);
        Rectangle r2 = new Rectangle(7.5, 4);

        System.out.println("Rectangle 1 -> Area: " + r1.area() + ", Perimeter: " + r1.perimeter());
        System.out.println("Rectangle 2 -> Area: " + r2.area() + ", Perimeter: " + r2.perimeter());
    }
}
