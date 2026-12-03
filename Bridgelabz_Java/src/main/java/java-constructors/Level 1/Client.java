/*
 * Problem: Client Management - Level 1 Constructors
 * Industry: Customer Relationship Management
 * Concepts: Constructors, Default Constructor, Parameterized Constructor
 * Scenario: Create a Client class to manage client information including client ID, name, email, and phone.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.Level 1;

import java.util.Scanner;

class Client {
    // Fields
    private String clientId;
    private String clientName;
    private String email;
    private String phone;

    // Default constructor
    public Client() {
        this.clientId = "C000";
        this.clientName = "Unknown";
        this.email = "unknown@example.com";
        this.phone = "000-000-0000";
    }

    // Parameterized constructor
    public Client(String clientId, String clientName, String email, String phone) {
        this.clientId = clientId;
        this.clientName = clientName;
        this.email = email;
        this.phone = phone;
    }

    // Method to display client details
    public void displayClientDetails() {
        System.out.println("Client ID: " + clientId);
        System.out.println("Name: " + clientName);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }
}

public class Client {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of clients to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Client[] clients = new Client[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Client " + (i + 1) + ":");
            System.out.print("Client ID: ");
            String clientId = scanner.nextLine();
            System.out.print("Client Name: ");
            String clientName = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();
            System.out.print("Phone: ");
            String phone = scanner.nextLine();

            clients[i] = new Client(clientId, clientName, email, phone);
        }

        System.out.println("\n========== CLIENT MANAGEMENT REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nClient " + (i + 1) + ":");
            clients[i].displayClientDetails();
        }

        scanner.close();
    }
}
