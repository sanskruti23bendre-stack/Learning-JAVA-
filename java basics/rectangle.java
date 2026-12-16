public class rectangle {
double length;
double breath;
rectangle(){
   this(1,1);

}
   rectangle(double side){
    this(side,side);
   } 
   rectangle(double length,double breath){
    this.length=length;
    this.breath=breath;
   }
   double calculateArea(){
    return length*breath;
   }
}

class rectangledemo{
    public static void main(String[] args) {
        rectangle r1 = new rectangle();
        rectangle r2 = new rectangle(5);
        rectangle r3 = new rectangle(4,6);

        System.out.println("Area of rectangle 1: " + r1.calculateArea());
        System.out.println("Area of rectangle 2: " + r2.calculateArea());
        System.out.println("Area of rectangle 3: " + r3.calculateArea());
    }
}