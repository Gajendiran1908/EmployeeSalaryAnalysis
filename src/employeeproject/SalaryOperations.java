package employeeproject;

public class SalaryOperations {

    public double calculateTotalSalary(Employee emp) {

        double total = 0;

        for(double salary : emp.getMonthlySalary()) {
            total += salary;
        }

        return total;
    }

    public double calculateAverageSalary(Employee emp) {

        double total = calculateTotalSalary(emp);

        return total / emp.getMonthlySalary().length;
    }
}