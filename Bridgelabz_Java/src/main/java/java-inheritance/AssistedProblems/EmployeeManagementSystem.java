/*
 * Problem: Employee Management System - Assisted Problems
 * Industry: Human Resources / Corporate
 * Concepts: Constructors, Inheritance, Method Overriding
 * Scenario: Create an Employee class as parent and derive Manager, Developer, and Tester classes.
 * Each employee type has different salary calculation and bonus rules.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.inheritance.AssistedProblems;

import java.util.Scanner;

// Parent class - Employee
class EmployeeManagementSystem {
    protected String employeeId;
    protected String employeeName;
    protected String department;
    protected double monthlySalary;

    public EmployeeManagementSystem(String employeeId, String employeeName, String department, double monthlySalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.monthlySalary = monthlySalary;
    }

    public double calculateMonthlySalary() {
        return monthlySalary;
    }

    public double calculateBonus() {
        return monthlySalary * 0.10;
    }

    public void displayEmployeeDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Monthly Salary: $" + monthlySalary);
        System.out.println("Bonus: $" + calculateBonus());
        System.out.println("Total Compensation: $" + (monthlySalary + calculateBonus()));
    }
}

// Child class - Manager extends EmployeeManagementSystem
class Manager extends EmployeeManagementSystem {
    private double performanceBonus;

    public Manager(String employeeId, String employeeName, String department, double monthlySalary, double performanceBonus) {
        super(employeeId, employeeName, department, monthlySalary);
        this.performanceBonus = performanceBonus;
    }

    @Override
    public double calculateBonus() {
        return monthlySalary * 0.20 + performanceBonus;
    }

    @Override
    public void displayEmployeeDetails() {
        super.displayEmployeeDetails();
        System.out.println("Performance Bonus: $" + performanceBonus);
        System.out.println("Total Compensation: $" + (monthlySalary + calculateBonus()));
    }
}

// Child class - Developer extends EmployeeManagementSystem
class Developer extends EmployeeManagementSystem {
    private int linesOfCodePerMonth;

    public Developer(String employeeId, String employeeName, String department, double monthlySalary, int linesOfCodePerMonth) {
        super(employeeId, employeeName, department, monthlySalary);
        this.linesOfCodePerMonth = linesOfCodePerMonth;
    }

    @Override
    public double calculateBonus() {
        return monthlySalary * 0.15;
    }

    @Override
    public void displayEmployeeDetails() {
        super.displayEmployeeDetails();
        System.out.println("Lines of Code Per Month: " + linesOfCodePerMonth);
    }
}

// Child class - Tester extends EmployeeManagementSystem
class Tester extends EmployeeManagementSystem {
    private int bugsFound;

    public Tester(String employeeId, String employeeName, String department, double monthlySalary, int bugsFound) {
        super(employeeId, employeeName, department, monthlySalary);
        this.bugsFound = bugsFound;
    }

    @Override
    public double calculateBonus() {
        return monthlySalary * 0.12 + (bugsFound * 50);
    }

    @Override
    public void displayEmployeeDetails() {
        super.displayEmployeeDetails();
        System.out.println("Bugs Found: " + bugsFound);
    }
}

public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of employees to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        EmployeeManagementSystem[] employees = new EmployeeManagementSystem[n];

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
            System.out.print("Employee Type (1=Manager, 2=Developer, 3=Tester): ");
            int type = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (type == 1) {
                System.out.print("Performance Bonus: ");
                double performanceBonus = scanner.nextDouble();
                scanner.nextLine();
                employees[i] = new Manager(employeeId, employeeName, department, monthlySalary, performanceBonus);
            } else if (type == 2) {
                System.out.print("Lines of Code Per Month: ");
                int linesOfCodePerMonth = scanner.nextInt();
                scanner.nextLine();
                employees[i] = new Developer(employeeId, employeeName, department, monthlySalary, linesOfCodePerMonth);
            } else if (type == 3) {
                System.out.print("Bugs Found: ");
                int bugsFound = scanner.nextInt();
                scanner.nextLine();
                employees[i] = new Tester(employeeId, employeeName, department, monthlySalary, bugsFound);
            } else {
                System.out.println("Invalid type, creating generic employee.");
                employees[i] = new EmployeeManagementSystem(employeeId, employeeName, department, monthlySalary);
            }
        }

        System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM REPORT ==========");
        double totalCompensation = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i + 1) + ":");
            employees[i].displayEmployeeDetails();
            totalCompensation += employees[i].calculateMonthlySalary() + employees[i].calculateBonus();
        }

        System.out.println("\nTotal Compensation for All Employees: $" + totalCompensation);

        scanner.close();
    }
}
