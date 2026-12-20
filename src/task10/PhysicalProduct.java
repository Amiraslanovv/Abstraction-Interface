package task10;

public class PhysicalProduct extends Product implements Deliverable{
    public PhysicalProduct(int id, String name, double price) {
        super(id, name, price);
    }
    double calculateDiscount(){
        return 0.1*price;
    }
    @Override
    void showDetails() {
        System.out.println("Physical Product: ID: "+id+" Name: "+name+" Price: "+price);
    }
    @Override
    public void deliver(){
        System.out.println(name+" is delivering.");
    }
}
