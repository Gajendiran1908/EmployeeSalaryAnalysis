package employeeproject;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name : ");
        String name = sc.nextLine();

        double[] salaries = new double[3];

        System.out.println("\nEnter Salaries for 3 Months");

        for(int i = 0; i < 3; i++) {
            System.out.print("Month " + (i + 1) + " Salary : ");
            salaries[i] = sc.nextDouble();
        }

        Employee emp = new Employee(id, name, salaries);

        SalaryOperations salaryObj = new SalaryOperations();
        VowelCounter vowelObj = new VowelCounter();
        NameReverser reverseObj = new NameReverser();

        double total = salaryObj.calculateTotalSalary(emp);
        double average = salaryObj.calculateAverageSalary(emp);
        int vowels = vowelObj.countVowels(emp.getEmpName());
        String reverseName = reverseObj.reverseName(emp.getEmpName());

        System.out.println("\n===== EMPLOYEE DETAILS =====");

        System.out.println("Employee ID : " + emp.getEmpId());
        System.out.println("Employee Name : " + emp.getEmpName());

        System.out.println("\nTotal Salary : " + total);
        System.out.println("Average Salary : " + average);

        System.out.println("\nNumber of Vowels : " + vowels);

        System.out.println("\nReversed Name : " + reverseName);

        sc.close();
    }
}