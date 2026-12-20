package task10;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Product[] products = {
                new DigitalProduct(1, "Claud Max", 100),
                new DigitalProduct(2, "Gemini Pro", 19.99),
                new PhysicalProduct(3, "Laptop", 1900.45),
                new PhysicalProduct(4, "Keyboard", 34.89),
                new PhysicalProduct(5, "Monitor", 240)
        };
        Product mostExpensive = products[0];
        for (Product p : products) {
            double discount = p.calculateDiscount();
            double lastPrice = p.price - discount;
            System.out.println(String.format("Discount: %.2f Final Price: %.2f", discount, lastPrice));
            p.showDetails();
            if (p instanceof Deliverable) {
                ((Deliverable) p).deliver();
            }
            System.out.println("-------------------");
            if (p.price > mostExpensive.price) {
                mostExpensive = p;
            }
        }
        System.out.println(String.format("Most expensive is: %s Price is: %.2f",
                mostExpensive.name, mostExpensive.price)
        );
        System.out.println("------------------------------");
        showByCategory(products);
    }

    public static void showByCategory(Product[] products) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose a category:" +
                "\n1-Digital Product" +
                "\n2-Physical Product" +
                "\n3-All Products");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                for (Product p : products) {
                    if (p instanceof DigitalProduct) {
                        p.showDetails();
                    }
                }
                break;
            case 2:
                for (Product p : products) {
                    if (p instanceof PhysicalProduct) {
                        p.showDetails();
                    }
                }
                break;
            case 3:
                for (Product p : products) {
                    p.showDetails();
                }
                break;
            default:
                System.out.println("Invalid choice.");
        }
        scanner.close();
    }
}
