package task5;

public class PartTimeEmployee extends Employee {
    double hourlyRate;
    double workingHours;

    public PartTimeEmployee(String name, int id, double hourlyRate, double workingHours) {
        super(name, id);
        this.hourlyRate = check(hourlyRate, "Hourly rate");
        this.workingHours = check(workingHours, "Working hours");
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * workingHours;
    }
}
