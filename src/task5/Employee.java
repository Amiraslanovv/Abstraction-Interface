package task5;

public abstract class Employee {
    String name;
    int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract double calculateSalary();

    public double check(double amount, String type) {
        if (amount < 0) {
            System.out.println(type + " can not be negative");
            return 0;
        }
        return amount;
    }
}
