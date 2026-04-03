import java.io.FileWriter;
import java.io.IOException;

public class PayrollSystem {
    public static void main(String[] args) {

        Employee[] employees = {
                new FullTimeEmployee("Alice", "E001", 60000),
                new PartTimeEmployee("Bob", "E002", 15.5, 80),
                new CommissionEmployee("Carol", "E003", 2000, 15000, 0.10),
                new FullTimeEmployee("Dave", "E004", -5000),      // invalid: negative salary
                new PartTimeEmployee("Eve", "E005", 20.0, -10)    // invalid: negative hours
        };

        double totalPayroll = 0;
        StringBuilder report = new StringBuilder();
        report.append("=== Payroll Report ===\n");

        for (Employee emp : employees) {
            System.out.println();
            double salary = emp.printPaySlip();
            totalPayroll += salary;

            // Build report entry
            report.append("Name: ").append(emp.name)
                    .append("  ID: ").append(emp.id)
                    .append("  Monthly Salary: $").append(salary)
                    .append("\n");
        }

        System.out.println("\nTotal Valid Monthly Payroll: $" + totalPayroll);
        report.append("\nTotal Valid Monthly Payroll: $").append(totalPayroll).append("\n");

        try (FileWriter fw = new FileWriter("payroll_report.txt")) {
            fw.write(report.toString());
            System.out.println("Report saved to payroll_report.txt");
        } catch (IOException e) {
            System.out.println("Failed to write report: " + e.getMessage());
        }
    }
}