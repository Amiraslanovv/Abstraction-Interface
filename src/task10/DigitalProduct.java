package task10;

public class DigitalProduct extends Product {

    public DigitalProduct(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    double calculateDiscount() {
        return 0.2 * price;
    }

    @Override
    void showDetails() {
        System.out.println("Digital Product: ID: "+id+" Name: "+name+" Price: "+price);
    }
}
