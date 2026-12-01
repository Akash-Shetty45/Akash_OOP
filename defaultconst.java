class BankAccount {
    String accountNumber;
    String accountHolder;
    double balance;
    
    BankAccount(String a, String b, double c) {
        accountNumber= a;
        accountHolder= b;
        balance=c;
    }
    void displayAccountInfo() {
        System.out.println("Account holder name "+ accountHolder);
        System.out.println("Account number "+accountNumber);
        System.out.println("Balance "+balance);
    }
}
public class defaultconst {
    public static void main(String[] args) {
        BankAccount B1= new BankAccount("1322425"," Akash",0.11);
        B1.displayAccountInfo();
    }
}