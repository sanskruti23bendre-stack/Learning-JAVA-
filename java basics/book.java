class books{
    String title;
    String author;
    int price;
// parameterized constructor
    books(String title, String author, int price){
        this.title = title;
        this.author = author;
        this.price = price;
    }
   
}
public class book{
    public static void main(String[] args) {
        books b1 = new books("the alchemist", "paulo coelho", 500);
        System.out.println("Title: " + b1.title + ", Author: " + b1.author + ", Price: " + b1.price);

        books b2 = new books("ikagai", "francesc miralles", 400);
        System.out.println("Title: " + b2.title + ", Author: " + b2.author + ", Price: " + b2.price);
    }

} 
