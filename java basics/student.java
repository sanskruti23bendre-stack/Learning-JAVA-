 class studentt{
        String name;
        int age;
        int rollno;
    }
    public class student{
    public static void main(String[] args){
       studentt s1 = new studentt();
       s1.name = "sanskruti";
       s1.age = 20;
       s1.rollno = 7;
       System.out.println("name" +s1.name);
        System.out.println("age" +s1.age);
        System.out.println("rollno" +s1.rollno);
      
        studentt s2 = new studentt();
       s2.name = "anuja";
       s2.age = 21;
       s2.rollno = 9;
       System.out.println("name" +s2.name);
        System.out.println("age" +s2.age);
        System.out.println("rollno" +s2.rollno);
    }}