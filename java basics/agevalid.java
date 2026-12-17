class InvalidAgeException extends Exception {
    InvalidAgeException(String str) {
        super(str);
    }
}

public class agevalid{

    void checkAge(int age) throws InvalidAgeException {
 
        if (age < 18) {
            throw new InvalidAgeException("Age is not valid to vote");
        } 
        else {
            System.out.println("You are eligible to vote");
        }
    }

    public static void main(String[] args) {

        agevalid obj = new agevalid();

        try {
            obj.checkAge(15);
        } 
        catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}