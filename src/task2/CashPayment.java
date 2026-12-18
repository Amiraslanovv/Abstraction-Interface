package task2;

public class CashPayment implements Payment {

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
        } else {
            System.out.println("You paid via Cash: " + amount + " AZN");
        }
    }

    @Override
    public void refund(double amount) {
        if (amount <= 0) {
            System.out.println("The refund amount must be greater than 0.");
        } else {
            System.out.println("You refunded via Cash: " + amount + " AZN");
        }
    }
}
