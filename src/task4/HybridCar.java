package task4;

public class HybridCar extends Vehicle implements Fuelable, Electric {
    public HybridCar(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    public void start() {
        System.out.println(brand + " started Hybrid");
    }

    @Override
    public void charge() {
        System.out.println(brand + " is charging");

    }

    @Override
    public void refuel() {
        System.out.println(brand + " is refueling");
    }
}
