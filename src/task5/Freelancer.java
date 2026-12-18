package task5;

public class Freelancer extends Employee {
    double projectPrice;
    int projectCount;

    public Freelancer(String name, int id, int projectCount, double projectPrice) {
        super(name, id);
        this.projectCount = (int) check(projectCount, "Project count");
        this.projectPrice = check(projectPrice, "Project price");
    }

    @Override
    public double calculateSalary() {
        return projectCount * projectPrice;
    }
}
