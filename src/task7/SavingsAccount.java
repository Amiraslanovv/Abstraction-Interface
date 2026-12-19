package task7;

public class SavingsAccount extends BankAccount implements Transferable {
    final double requiredBalance = 100;

    public SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
        if (balance < requiredBalance) {
            System.out.println("Minimum balance for saving account is " + requiredBalance + " AZN.");
            this.balance = requiredBalance;
        }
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
        if (balance - amount < requiredBalance) {
            System.out.println("Savings account balance is less than required balance.");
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
        System.out.println("Deposited " + amount + " AZN to your Saving account.");
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdraw amount must be greater than 0.");
            return;
        }
        if (balance - amount < requiredBalance) {
            System.out.println("Withdraw failed. Minimum required balance is " + requiredBalance + " AZN.");
            return;
        }
        balance -= amount;
        System.out.println("Withdrew " + amount + " AZN from your Saving account.");
    }
}
