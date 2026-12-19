package task7;

public class CurrentAccount extends BankAccount implements Transferable {

    public CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void transfer(BankAccount target, double amount) {
        if (target == this || target == null) {
            System.out.println("Invalid target account.");
            return;
        }
        if (amount <= 0) {
            System.out.println("Transfer amount must be greater than 0.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }
        balance -= amount;
        target.balance += amount;
        System.out.println("Transferred " + amount + " AZN from " + accountNumber + " to " + target.accountNumber);

    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than 0.");
            return;
        }
        balance += amount;
        System.out.println("Deposited " + amount + " AZN to Current account");
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdraw amount must be greater than 0.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }
        balance -= amount;
        System.out.println("Withdraw " + amount + " AZN from Current account");
    }
}
