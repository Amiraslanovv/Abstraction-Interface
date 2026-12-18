package task4;

public class Car extends Vehicle implements Fuelable {
    public Car(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    public void start() {
        System.out.println(brand + " started with fuel");
    }

    @Override
    public void refuel() {
        System.out.println(brand + " is refueling");
    }
}
