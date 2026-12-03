
/*
 * Problem 5: Employee Hierarchical Reporting System
 * Industry: Human Resources
 * Difficulty: Medium
 * Functional concepts: Optional, map(), flatMap(), filter(), orElseThrow(), Stream API
 * Scenario: A multinational company maintains employee reporting relationships. Each employee may
 * have a reporting manager, and that manager may have another manager. Retrieve reporting details
 * safely when a manager is missing or an employee is at the top of the hierarchy.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java_optional_interface;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

// Employee class
class Employee {
    private final String employeeId;
    private final String employeeName;
    private final String department;
    private final double salary;
    private final String managerId; // Optional - can be null for top-level employees

    public Employee(String employeeId, String employeeName, String department,
                    double salary, String managerId) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.salary = salary;
        this.managerId = managerId;
    }

    public String getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
    public String getManagerId() { return managerId; }
}

// Repository to find employee by ID using Optional
class EmployeeRepository {
    private final List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public Optional<Employee> findById(String employeeId) {
        return employees.stream()
                .filter(e -> e.getEmployeeId().equals(employeeId))
                .findFirst();
    }
}

// Custom exception for employee not found
class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}

public class EmployeeHierarchicalReportingSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeRepository repo = new EmployeeRepository();

        // Pre-populate sample employees
        repo.addEmployee(new Employee("E101", "Raj", "IT", 150000, "E102"));
        repo.addEmployee(new Employee("E102", "Priya", "IT", 180000, "E103"));
        repo.addEmployee(new Employee("E103", "Arjun", "IT", 220000, null)); // Top level
        repo.addEmployee(new Employee("E104", "Sneha", "HR", 90000, "E105"));
        repo.addEmployee(new Employee("E105", "Kiran", "HR", 120000, null)); // Top level

        System.out.println("========== EMPLOYEE HIERARCHY ==========\n");

        System.out.print("Enter number of searches: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter employee ID to search: ");
            String employeeId = scanner.nextLine();

            // Use Optional<Employee> from repository
            // Use orElseThrow() to throw custom exception if employee does not exist
            Employee employee;
            try {
                employee = repo.findById(employeeId)
                        .orElseThrow(() -> new EmployeeNotFoundException("Employee not found: " + employeeId));
            } catch (EmployeeNotFoundException e) {
                System.out.println("\nEmployee: " + employeeId);
                System.out.println("ERROR: " + e.getMessage());
                System.out.println();
                continue;
            }

            System.out.println("\nEmployee: " + employee.getEmployeeName());

            // Use flatMap() to navigate hierarchy: Employee -> Manager -> Manager's Manager
            // map() retrieves manager names from Optional<Employee>

            // Direct manager
            String directManagerName = Optional.ofNullable(employee.getManagerId())
                    .flatMap(mgrId -> repo.findById(mgrId)) // Optional<Employee> (manager)
                    .map(Employee::getEmployeeName)         // Optional<String> (manager name)
                    .orElse("Not Available");

            // Manager's manager
            String managersManagerName = Optional.ofNullable(employee.getManagerId())
                    .flatMap(mgrId -> repo.findById(mgrId)) // Optional<Employee> (direct manager)
                    .flatMap(mgr -> Optional.ofNullable(mgr.getManagerId())) // Optional<String> (manager's manager ID)
                    .flatMap(mgrId -> repo.findById(mgrId)) // Optional<Employee> (manager's manager)
                    .map(Employee::getEmployeeName)         // Optional<String> (manager's manager name)
                    .orElse("Not Available");

            System.out.println("Direct Manager: " + directManagerName);
            System.out.println("Manager's Manager: " + managersManagerName);

            // Determine hierarchy status
            String hierarchyStatus;
            if (employee.getManagerId() == null) {
                hierarchyStatus = "TOP LEVEL EMPLOYEE";
            } else if (managersManagerName.equals("Not Available")) {
                hierarchyStatus = "PARTIAL";
            } else {
                hierarchyStatus = "COMPLETE";
            }

            System.out.println("Hierarchy Status: " + hierarchyStatus);
            System.out.println();
        }

        System.out.println("========================================");
        scanner.close();
    }
}
