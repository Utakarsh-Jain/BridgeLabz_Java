/*
 * Problem: Project Management - Level 1 Constructors
 * Industry: Project Management
 * Concepts: Constructors, Default Constructor, Parameterized Constructor
 * Scenario: Create a Project class to manage project information including project ID, name, client, and budget.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.Level 1;

import java.util.Scanner;

class Project {
    // Fields
    private String projectId;
    private String projectName;
    private String client;
    private double budget;

    // Default constructor
    public Project() {
        this.projectId = "P000";
        this.projectName = "Unknown";
        this.client = "Unknown";
        this.budget = 0.0;
    }

    // Parameterized constructor
    public Project(String projectId, String projectName, String client, double budget) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.client = client;
        this.budget = budget;
    }

    // Method to display project details
    public void displayProjectDetails() {
        System.out.println("Project ID: " + projectId);
        System.out.println("Project Name: " + projectName);
        System.out.println("Client: " + client);
        System.out.println("Budget: $" + budget);
    }
}

public class Project {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of projects to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Project[] projects = new Project[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Project " + (i + 1) + ":");
            System.out.print("Project ID: ");
            String projectId = scanner.nextLine();
            System.out.print("Project Name: ");
            String projectName = scanner.nextLine();
            System.out.print("Client: ");
            String client = scanner.nextLine();
            System.out.print("Budget: ");
            double budget = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            projects[i] = new Project(projectId, projectName, client, budget);
        }

        System.out.println("\n========== PROJECT MANAGEMENT REPORT ==========");
        double totalBudget = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nProject " + (i + 1) + ":");
            projects[i].displayProjectDetails();
            totalBudget += projects[i].getProjectBudget();
        }

        System.out.println("\nTotal Budget for All Projects: $" + totalBudget);

        scanner.close();
    }
}
