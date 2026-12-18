package task2;

public class OnlinePayment implements Payment {

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
        } else {
            System.out.println("You paid via Online: " + amount + " AZN");
        }
    }

    @Override
    public void refund(double amount) {
        if (amount <= 0) {
            System.out.println("The refund amount must be greater than 0.");
        } else {
            System.out.println("You refunded via Online: " + amount + " AZN");
        }
    }
}
