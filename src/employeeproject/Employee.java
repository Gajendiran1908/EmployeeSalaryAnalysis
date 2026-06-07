package employeeproject;

public class Employee {

    private int empId;
    private String empName;
    private double[] monthlySalary;

    public Employee(int empId, String empName, double[] monthlySalary) {
        this.empId = empId;
        this.empName = empName;
        this.monthlySalary = monthlySalary;
    }

    public int getEmpId() {
        return empId;
    }

    public String getEmpName() {
        return empName;
    }

    public double[] getMonthlySalary() {
        return monthlySalary;
    }
}