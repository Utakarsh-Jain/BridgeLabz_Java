/*
 * Problem: Employee Profile Management - Access Modifiers
 * Industry: Human Resources / Corporate
 * Concepts: Constructors, Access Modifiers (private, public, protected)
 * Scenario: Create an Employee class with private fields and public methods.
 * Demonstrate access modifiers for data encapsulation.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.AccessModifiers;

import java.util.Scanner;

class Employee {
    // Private fields - encapsulation
    private String employeeId;
    private String employeeName;
    private String department;
    private double salary;

    // Public constructor - accessible from anywhere
    public Employee(String employeeId, String employeeName, String department, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.salary = salary;
    }

    // Public methods - accessible from anywhere
    public String getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    // Public method to update salary
    public void updateSalary(double newSalary) {
        if (newSalary > 0) {
            this.salary = newSalary;
            System.out.println("Salary updated successfully.");
        } else {
            System.out.println("Invalid salary amount.");
        }
    }

    // Public method to calculate annual salary
    public double calculateAnnualSalary() {
        return salary * 12;
    }

    // Public method to display employee details
    public void displayEmployeeDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Monthly Salary: $" + salary);
        System.out.println("Annual Salary: $" + calculateAnnualSalary());
    }
}

public class EmployeeProfileManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of employees to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1) + ":");
            System.out.print("Employee ID: ");
            String employeeId = scanner.nextLine();
            System.out.print("Employee Name: ");
            String employeeName = scanner.nextLine();
            System.out.print("Department: ");
            String department = scanner.nextLine();
            System.out.print("Monthly Salary: ");
            double salary = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            employees[i] = new Employee(employeeId, employeeName, department, salary);
        }

        System.out.println("\n========== EMPLOYEE PROFILE MANAGEMENT REPORT ==========");
        double totalAnnualSalary = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i + 1) + ":");
            employees[i].displayEmployeeDetails();
            totalAnnualSalary += employees[i].calculateAnnualSalary();
        }

        System.out.println("\nTotal Annual Salary for All Employees: $" + totalAnnualSalary);

        scanner.close();
    }
}
