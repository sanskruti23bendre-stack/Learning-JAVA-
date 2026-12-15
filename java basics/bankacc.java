public class bankacc {
    String accno;
    double balance;

    public bankacc(String accno, double balance) {
        this.accno = accno;
        this.balance = balance;
    }
     
    void deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited: " + amount);
    }
    
    void display() {
        System.out.println("Account Number: " + accno);
        System.out.println("Balance: " + balance);
    }

    public class Bankdemo{
        public static void main(String[] args) {
            bankacc account = new bankacc("123456789", 100);
            account.display();
            account.deposit(500.0);
            account.display();
        }
    }
}
