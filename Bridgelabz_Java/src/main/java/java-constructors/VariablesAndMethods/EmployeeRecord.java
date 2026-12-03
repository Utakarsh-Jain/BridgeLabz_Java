/*
 * Problem: Employee Record Management - Variables and Methods
 * Industry: Human Resources / Corporate
 * Concepts: Constructors, Instance Variables, Methods, Instance Methods
 * Scenario: Create an Employee class with instance variables for employee details and methods to calculate bonus and display details.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.VariablesAndMethods;

import java.util.Scanner;

class EmployeeRecord {
    // Instance variables
    private String employeeId;
    private String employeeName;
    private String department;
    private double monthlySalary;

    // Constructor
    public EmployeeRecord(String employeeId, String employeeName, String department, double monthlySalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.monthlySalary = monthlySalary;
    }

    // Instance method to calculate annual salary
    public double calculateAnnualSalary() {
        return monthlySalary * 12;
    }

    // Instance method to calculate bonus (10% of annual salary)
    public double calculateBonus() {
        return calculateAnnualSalary() * 0.10;
    }

    // Instance method to display employee details
    public void displayEmployeeDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Monthly Salary: $" + monthlySalary);
        System.out.println("Annual Salary: $" + calculateAnnualSalary());
        System.out.println("Bonus: $" + calculateBonus());
    }
}

public class EmployeeRecord {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of employees to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        EmployeeRecord[] employees = new EmployeeRecord[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1) + ":");
            System.out.print("Employee ID: ");
            String employeeId = scanner.nextLine();
            System.out.print("Employee Name: ");
            String employeeName = scanner.nextLine();
            System.out.print("Department: ");
            String department = scanner.nextLine();
            System.out.print("Monthly Salary: ");
            double monthlySalary = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            employees[i] = new EmployeeRecord(employeeId, employeeName, department, monthlySalary);
        }

        System.out.println("\n========== EMPLOYEE RECORD MANAGEMENT REPORT ==========");
        double totalAnnualSalary = 0;
        double totalBonus = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i + 1) + ":");
            employees[i].displayEmployeeDetails();
            totalAnnualSalary += employees[i].calculateAnnualSalary();
            totalBonus += employees[i].calculateBonus();
        }

        System.out.println("\nTotal Annual Salary for All Employees: $" + totalAnnualSalary);
        System.out.println("Total Bonus for All Employees: $" + totalBonus);

        scanner.close();
    }
}
