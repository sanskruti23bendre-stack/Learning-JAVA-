public class studentdemo {
    String name;
    int rollno;
    int[] marks;


    studentdemo( String name, int rollno, int[] marks){
        this.name = name;
        this.rollno = rollno;
        this.marks = marks;
    }

    int calculateTotalMarks(){
        int total = 0;
        for(int mark : marks){
            total += mark;
        }
        return total;

    }

    double calculateAverageMarks(){
        return (double)calculateTotalMarks()/marks.length;
    }
    void displayresult(){
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollno);
        System.out.println("Total Marks: " + calculateTotalMarks());
        System.out.println("Average Marks: " + calculateAverageMarks());}

        public class Studentresultdemo{
          public static void main(String [] args){
            int[] marks1 = {85, 90, 78};
            studentdemo student1 = new studentdemo("aditi", 11, marks1);
            student1.displayresult();
          } 
        }
}