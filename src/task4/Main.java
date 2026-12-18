package task4;

public class Main {
    static void main() {
        Vehicle[] vehicles = {new Car("BMW", 270),
                new ElectricCar("Tesla", 250),
                new HybridCar("Toyota", 200)};
        for (Vehicle vehicle : vehicles) {
            vehicle.showInfo();
            vehicle.start();
            if (vehicle instanceof Fuelable) {
                ((Fuelable) vehicle).refuel();
            }
            if (vehicle instanceof Electric) {
                ((Electric) vehicle).charge();
            }
            System.out.println("--------------------");
        }
    }
}
