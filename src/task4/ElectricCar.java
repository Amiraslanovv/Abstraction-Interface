package task4;

public class ElectricCar extends Vehicle implements Electric {
    public ElectricCar(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    public void start() {
        System.out.println(brand + " started with electric");
    }

    public void charge() {
        System.out.println(brand + " is charging");
    }
}
