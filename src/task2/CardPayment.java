package task2;

public class CardPayment implements Payment {

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0.");
        } else {
            System.out.println("You paid via Card: " + amount + " AZN");
        }
    }

    @Override
    public void refund(double amount) {
        if (amount <= 0) {
            System.out.println("The refund mount must be greater than 0.");
        } else {
            System.out.println("You refunded via Card: " + amount + " AZN");
        }
    }
}
