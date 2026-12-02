package reports;

import transaction.Account;

public class TransactionReport {
    public void generateReport(Account acc) {
        System.out.println("=== TRANSACTION REPORT ===");
        System.out.println("Account Number  : " + acc.accountNumber);
        System.out.println("Last Activity   : " + acc.lastTransaction);
        System.out.println("Current Balance : Rs." + acc.balance);
    }
}