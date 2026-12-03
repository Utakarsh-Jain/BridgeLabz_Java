/*
 * Problem: Employee Record Management - Level 1
 * Industry: Human Resources / Corporate
 * Concepts: Classes, Objects, Encapsulation
 * Scenario: Create an Employee class to manage employee information including employee ID, name, department, and salary.
 * Methods to calculate annual salary and display employee details.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.classes-and-objects.Level 1;

import java.util.Scanner;

class Employee {
    // Encapsulated fields - private to protect data
    private String employeeId;
    private String employeeName;
    private String department;
    private double monthlySalary;

    // Parameterized constructor
    public Employee(String employeeId, String employeeName, String department, double monthlySalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.monthlySalary = monthlySalary;
    }

    // Getter methods - controlled access to encapsulated fields
    public String getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    // Method to calculate annual salary
    public double calculateAnnualSalary() {
        return monthlySalary * 12;
    }

    // Method to display employee details
    public void displayEmployeeDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Monthly Salary: $" + monthlySalary);
        System.out.println("Annual Salary: $" + calculateAnnualSalary());
    }
}

public class EmployeeRecordManagement {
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
            double monthlySalary = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            employees[i] = new Employee(employeeId, employeeName, department, monthlySalary);
        }

        System.out.println("\n========== EMPLOYEE RECORD MANAGEMENT REPORT ==========");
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
