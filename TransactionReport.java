package reports;

import transaction.program6_transaction;

public class TransactionReport {
    public void generateReport(program6_transaction account) {
        System.out.println("--- TRANSACTION REPORT ---");
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Current Balance: "+ account.getBalance());
        System.out.println("--------------------------");
    }
}
