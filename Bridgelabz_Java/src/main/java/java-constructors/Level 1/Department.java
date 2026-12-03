/*
 * Problem: Department Management - Level 1 Constructors
 * Industry: Corporate / Organization
 * Concepts: Constructors, Default Constructor, Parameterized Constructor
 * Scenario: Create a Department class to manage department information including department ID, name, and location.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.Level 1;

import java.util.Scanner;

class Department {
    // Fields
    private String departmentId;
    private String departmentName;
    private String location;

    // Default constructor
    public Department() {
        this.departmentId = "D000";
        this.departmentName = "General";
        this.location = "Head Office";
    }

    // Parameterized constructor
    public Department(String departmentId, String departmentName, String location) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.location = location;
    }

    // Method to display department details
    public void displayDepartmentDetails() {
        System.out.println("Department ID: " + departmentId);
        System.out.println("Department Name: " + departmentName);
        System.out.println("Location: " + location);
    }
}

public class Department {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of departments to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Department[] departments = new Department[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Department " + (i + 1) + ":");
            System.out.print("Department ID: ");
            String departmentId = scanner.nextLine();
            System.out.print("Department Name: ");
            String departmentName = scanner.nextLine();
            System.out.print("Location: ");
            String location = scanner.nextLine();

            departments[i] = new Department(departmentId, departmentName, location);
        }

        System.out.println("\n========== DEPARTMENT MANAGEMENT REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nDepartment " + (i + 1) + ":");
            departments[i].displayDepartmentDetails();
        }

        scanner.close();
    }
}
