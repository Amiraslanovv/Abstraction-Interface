package task7;

public abstract class BankAccount {
    int accountNumber;
    double balance;

    public BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        if (balance < 0) {
            System.out.println("Balance cannot be negative.");
            this.balance = 0;
        } else {
            this.balance = balance;
        }
    }

    public abstract void deposit(double amount);

    public abstract void withdraw(double amount);
}
