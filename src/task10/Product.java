package task10;

public abstract class Product {
    int id;
    String name;
    double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        if (price < 0) {
            System.out.println("Price cannot be negative, set to 0.");
            this.price = 0;
        } else {
            this.price = price;
        }
    }

    abstract double calculateDiscount();

    abstract void showDetails();

}
