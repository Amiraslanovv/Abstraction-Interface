package task5;

public class Main {
    static void main(String[] args) {
        Employee[] employees = {
                new FullTimeEmployee("Amil", 1, 1600.3),
                new Freelancer("Rashad", 2, 4, 340.5),
                new PartTimeEmployee("Ruslan", 3, 45.2, 5),
                new PartTimeEmployee("Sadiq", 4, 36, 4),
                new FullTimeEmployee("Ilkin", 5, 1300.65)
        };
        Employee maxPaid = employees[0];
        double maxSalary = maxPaid.calculateSalary();
        for (Employee e : employees) {
            if (e.calculateSalary() > maxSalary) {
                maxSalary = e.calculateSalary();
                maxPaid = e;
            }
            System.out.println("ID: " + e.id + "\nName: " + e.name + "\nSalary: " + e.calculateSalary());
            System.out.println("--------------------");
        }
        System.out.println(maxPaid.name + " gets highest Salary: " + maxSalary);
    }
}
