package task2;

public class Main {
    void main(String[] args1) {
        Payment[] payments = new Payment[3];
        payments[0] = new CashPayment();
        payments[1] = new CardPayment();
        payments[2] = new OnlinePayment();
        for (Payment payment : payments) {
            payment.pay(2942.55);
            payment.refund(100.24);
            payment.refund(-123.45);
        }
    }
}
