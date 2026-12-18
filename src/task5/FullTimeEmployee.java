package task5;

public class FullTimeEmployee extends Employee {
    double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = check(monthlySalary, "Monthly Salary");
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}
