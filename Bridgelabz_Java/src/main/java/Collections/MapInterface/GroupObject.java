
/*
 * Group Objects by Property
 * Given a list of Employee objects, group them by their department
 * using a Map<Department, List<Employee>>.
 * Input is taken from the user.
 *
 * Concepts: ArrayList, HashMap, List, Map, Scanner
 */

package main.java.Collections.MapInterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

// Class representing an Employee
class Employee {

    // Data members to store employee details
    private String name;
    private String department;

    // Constructor to initialize employee details
    public Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }

    // Getter method to return employee name
    public String getName() {
        return name;
    }

    // Getter method to return employee department
    public String getDepartment() {
        return department;
    }

    // Override toString() to display employee details
    @Override
    public String toString() {
        return name + " (" + department + ")";
    }
}

public class GroupObject {

    // Method to group employees according to their departments
    public static Map<String, List<Employee>> groupByDepartment(List<Employee> employees) {

        // Create a HashMap where department is the key
        // and a list of employees is the value
        Map<String, List<Employee>> groupedByDepartment = new HashMap<>();

        // Iterate through the list of all employees
        for (Employee employee : employees) {

            // Get the department of the current employee
            String department = employee.getDepartment();

            // Check whether the department already exists in the map
            // If it does not exist, create a new ArrayList
            // Then add the employee to the corresponding department list
            groupedByDepartment.computeIfAbsent(department, k -> new ArrayList<>()).add(employee);
        }

        // Return the final map containing employees grouped by department
        return groupedByDepartment;
    }

    public static void main(String[] args) {

        // Create Scanner object to take input from the user
        Scanner scanner = new Scanner(System.in);

        // Ask the user to enter the total number of employees
        System.out.print("Enter number of employees: ");
        int n = scanner.nextInt();

        // Consume the leftover newline character
        scanner.nextLine();

        // Create an ArrayList to store Employee objects
        List<Employee> employees = new ArrayList<>();

        // Accept employee details from the user
        for (int i = 0; i < n; i++) {

            // Read employee name
            System.out.print("Enter employee name: ");
            String name = scanner.nextLine();

            // Read employee department
            System.out.print("Enter department: ");
            String department = scanner.nextLine();

            // Create an Employee object and add it to the ArrayList
            employees.add(new Employee(name, department));
        }

        // Call method to group employees by their departments
        Map<String, List<Employee>> groupedByDepartment = groupByDepartment(employees);

        // Display employees grouped department-wise
        System.out.println("\nGrouped by Department:");
        System.out.println(groupedByDepartment);

        // Close Scanner
        scanner.close();
    }
}
