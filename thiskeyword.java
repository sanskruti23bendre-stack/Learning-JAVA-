public class thiskeyword{
    public static void main(String[] args) {

        Demo obj = new Demo(10, 20);
        obj.display();

    }
}
class Demo {
    int c;
    int d;

    Demo(int a, int b) {
        this.c = a;
        this.d = b;
    }

    void display() {
        System.out.println("Addition of two numbers is : " + (c + d));
    }
}
