public class PartTimeEmployee extends Employee {
    double hourlyRate;
    int hoursWorked;

    public PartTimeEmployee(String name, String id, double hourlyRate, int hoursWorked) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateMonthlySalary() throws InvalidSalaryException {
        if (hourlyRate <= 0) {
            throw new InvalidSalaryException("Hourly rate must be greater than 0.");
        }
        if (hoursWorked <= 0) {
            throw new InvalidSalaryException("Hours worked must be greater than 0.");
        }
        return hourlyRate * hoursWorked;
    }
}