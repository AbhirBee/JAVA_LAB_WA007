import transaction.Account;
import reports.TransactionReport;

public class Bank_lab4 {
    public static void main(String[] args) {
        System.out.println("ABHIRAAM BHAT - WA007");
        Account acc = new Account("ACC1001", 5000.0);
        TransactionReport report = new TransactionReport();

        acc.deposit(1500.0);
        report.generateReport(acc);

        acc.withdraw(2000.0);
        report.generateReport(acc);
    }
}