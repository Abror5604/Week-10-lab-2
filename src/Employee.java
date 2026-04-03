public abstract class Employee {
    String name;
    String id;

    public Employee(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public abstract double calculateMonthlySalary() throws InvalidSalaryException;

    public double printPaySlip() {
        try {
            double salary = calculateMonthlySalary();
            System.out.println("=== Pay Slip ===");
            System.out.println("Name: " + name + " | ID: " + id);
            System.out.println("Monthly Salary: $" + salary);
            return salary;
        } catch (InvalidSalaryException e) {
            System.out.println("=== Pay Slip ===");
            System.out.println("Name: " + name + " | ID: " + id);
            System.out.println("ERROR: " + e.getMessage());
            return 0;
        }
    }
}