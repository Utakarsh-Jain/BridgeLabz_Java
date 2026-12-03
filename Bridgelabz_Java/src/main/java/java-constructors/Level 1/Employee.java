/*
 * Problem: Employee Management - Level 1 Constructors
 * Industry: Human Resources / Corporate
 * Concepts: Constructors, Default Constructor, Parameterized Constructor
 * Scenario: Create an Employee class with default and parameterized constructors to manage employee details.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.Level 1;

import java.util.Scanner;

class Employee {
    // Fields
    private String employeeId;
    private String employeeName;
    private String department;
    private double salary;

    // Default constructor
    public Employee() {
        this.employeeId = "E000";
        this.employeeName = "Unknown";
        this.department = "General";
        this.salary = 0.0;
    }

    // Parameterized constructor
    public Employee(String employeeId, String employeeName, String department, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.salary = salary;
    }

    // Method to display employee details
    public void displayEmployeeDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Salary: $" + salary);
    }
}

public class Employee {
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
            System.out.print("Salary: ");
            double salary = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            employees[i] = new Employee(employeeId, employeeName, department, salary);
        }

        System.out.println("\n========== EMPLOYEE MANAGEMENT REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i + 1) + ":");
            employees[i].displayEmployeeDetails();
        }

        scanner.close();
    }
}
