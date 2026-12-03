
/*
 * Problem: Employee Management System with Abstraction and Polymorphism
 * Industry: Human Resources / Corporate
 * Concepts: Abstract Class, Abstract Method, Inheritance, Polymorphism, Encapsulation
 * Scenario: An organization manages different types of employees (Full-Time, Part-Time, Contract).
 * Each employee type has different salary calculation logic. Use abstraction to define common
 * employee behavior and polymorphism to calculate salaries dynamically at runtime.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.encapsulationpolymorphismabstractioninterfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Abstract class defining common employee behavior
abstract class Employee {
    // Encapsulated fields - private to protect data
    private String employeeId;
    private String employeeName;
    private String department;

    // Constructor to initialize employee details
    public Employee(String employeeId, String employeeName, String department) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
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

    // Abstract method - each employee type calculates salary differently
    public abstract double calculateMonthlySalary();

    // Abstract method - each employee type has different bonus rules
    public abstract double calculateBonus();

    // Concrete method - common behavior for all employees
    public void displayEmployeeDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + employeeName);
        System.out.println("Department: " + department);
        System.out.println("Monthly Salary: " + calculateMonthlySalary());
        System.out.println("Bonus: " + calculateBonus());
        System.out.println("Total Compensation: " + (calculateMonthlySalary() + calculateBonus()));
    }
}

// Full-time employee - concrete implementation of abstract Employee class
class FullTimeEmployee extends Employee {
    private double monthlySalary;
    private double annualBonusPercentage;

    public FullTimeEmployee(String employeeId, String employeeName, String department,
                            double monthlySalary, double annualBonusPercentage) {
        super(employeeId, employeeName, department);
        this.monthlySalary = monthlySalary;
        this.annualBonusPercentage = annualBonusPercentage;
    }

    // Polymorphic implementation - full-time salary is fixed monthly
    @Override
    public double calculateMonthlySalary() {
        return monthlySalary;
    }

    // Polymorphic implementation - full-time bonus is percentage of annual salary
    @Override
    public double calculateBonus() {
        return monthlySalary * 12 * (annualBonusPercentage / 100);
    }
}

// Part-time employee - concrete implementation of abstract Employee class
class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorkedPerMonth;

    public PartTimeEmployee(String employeeId, String employeeName, String department,
                            double hourlyRate, int hoursWorkedPerMonth) {
        super(employeeId, employeeName, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorkedPerMonth = hoursWorkedPerMonth;
    }

    // Polymorphic implementation - part-time salary is hourly * hours worked
    @Override
    public double calculateMonthlySalary() {
        return hourlyRate * hoursWorkedPerMonth;
    }

    // Polymorphic implementation - part-time bonus is fixed amount
    @Override
    public double calculateBonus() {
        return 5000.0;
    }
}

// Contract employee - concrete implementation of abstract Employee class
class ContractEmployee extends Employee {
    private double contractRatePerDay;
    private int daysWorkedPerMonth;

    public ContractEmployee(String employeeId, String employeeName, String department,
                            double contractRatePerDay, int daysWorkedPerMonth) {
        super(employeeId, employeeName, department);
        this.contractRatePerDay = contractRatePerDay;
        this.daysWorkedPerMonth = daysWorkedPerMonth;
    }

    // Polymorphic implementation - contract salary is rate * days worked
    @Override
    public double calculateMonthlySalary() {
        return contractRatePerDay * daysWorkedPerMonth;
    }

    // Polymorphic implementation - contract employees get no bonus
    @Override
    public double calculateBonus() {
        return 0.0;
    }
}

public class EmployeeManagementWithAbstraction {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Employee> employees = new ArrayList<>();

        System.out.print("Enter number of employees to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1) + ":");
            System.out.print("Employee ID: ");
            String id = scanner.nextLine();
            System.out.print("Employee Name: ");
            String name = scanner.nextLine();
            System.out.print("Department: ");
            String dept = scanner.nextLine();
            System.out.print("Employee Type (1=FullTime, 2=PartTime, 3=Contract): ");
            int type = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (type) {
                case 1:
                    System.out.print("Monthly Salary: ");
                    double monthlySalary = scanner.nextDouble();
                    System.out.print("Annual Bonus Percentage: ");
                    double bonusPercent = scanner.nextDouble();
                    scanner.nextLine();
                    employees.add(new FullTimeEmployee(id, name, dept, monthlySalary, bonusPercent));
                    break;
                case 2:
                    System.out.print("Hourly Rate: ");
                    double hourlyRate = scanner.nextDouble();
                    System.out.print("Hours Worked Per Month: ");
                    int hoursWorked = scanner.nextInt();
                    scanner.nextLine();
                    employees.add(new PartTimeEmployee(id, name, dept, hourlyRate, hoursWorked));
                    break;
                case 3:
                    System.out.print("Contract Rate Per Day: ");
                    double contractRate = scanner.nextDouble();
                    System.out.print("Days Worked Per Month: ");
                    int daysWorked = scanner.nextInt();
                    scanner.nextLine();
                    employees.add(new ContractEmployee(id, name, dept, contractRate, daysWorked));
                    break;
                default:
                    System.out.println("Invalid type, skipping employee.");
                    i--;
                    break;
            }
        }

        System.out.println("\n========== EMPLOYEE MANAGEMENT REPORT ==========");
        for (Employee emp : employees) {
            emp.displayEmployeeDetails();
            System.out.println("----------------------------------------");
        }

        scanner.close();
    }
}
