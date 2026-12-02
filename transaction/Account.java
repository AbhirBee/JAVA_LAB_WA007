package transaction;

public class Account {
    public String accountNumber;
    public double balance;
    public String lastTransaction;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.lastTransaction = "Account opened with Rs." + balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            lastTransaction = "Deposited Rs." + amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            lastTransaction = "Withdrew Rs." + amount;
        } else {
            lastTransaction = "Failed withdrawal of Rs." + amount + " (Insufficient balance)";
        }
    }
}