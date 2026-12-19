package task7;

public class Main {
    static void main(String[] args) {
        SavingsAccount savingsAccount = new SavingsAccount(1, 300);
        CurrentAccount currentAccount = new CurrentAccount(2, 200);
        savingsAccount.deposit(100);
        savingsAccount.withdraw(-100);
        System.out.println("--------------------");
        savingsAccount.transfer(currentAccount, 50);
        currentAccount.transfer(savingsAccount, 150);
        currentAccount.transfer(savingsAccount, 100);
        currentAccount.withdraw(100);
        System.out.println("---------------------");
        System.out.println("Saving Account balance:" + savingsAccount.balance);
        System.out.println("Current Account balance:" + currentAccount.balance);
    }
}
