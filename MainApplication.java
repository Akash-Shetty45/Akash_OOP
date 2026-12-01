import transaction.program6_transaction;
import reports.TransactionReport;

public class MainApplication {
    public static void main(String[] args) {
        program6_transaction myAccount = new program6_transaction("ACC12345", 5500);
        TransactionReport reportGenerator = new TransactionReport();

        System.out.println("Initial State:");
        reportGenerator.generateReport(myAccount);

        myAccount.deposit(5000.0);
        System.out.println("After Deposit of 5000.00:");
        reportGenerator.generateReport(myAccount);

        boolean withdrawalSuccess = myAccount.withdraw(1000);
        System.out.println("After Withdrawal of 1000.00 (Success: " + withdrawalSuccess + "):");
        reportGenerator.generateReport(myAccount);
    }
}
