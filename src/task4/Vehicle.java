package task4;

public abstract class Vehicle {
    String brand;
    int speed;
    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
    public abstract void start();
    public void showInfo(){
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}
