/*
 * Problem: Restaurant Order Management - Level 2
 * Industry: Restaurant / Food Service
 * Concepts: Classes, Objects, Encapsulation
 * Scenario: Create an Order class to manage restaurant orders including order ID, customer name, item name, quantity, and price per item.
 * Methods to calculate total order amount and display order details.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.classes-and-objects.Level 2;

import java.util.Scanner;

class Order {
    // Encapsulated fields - private to protect data
    private String orderId;
    private String customerName;
    private String itemName;
    private int quantity;
    private double pricePerItem;

    // Parameterized constructor
    public Order(String orderId, String customerName, String itemName, int quantity, double pricePerItem) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.itemName = itemName;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    // Getter methods - controlled access to encapsulated fields
    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPricePerItem() {
        return pricePerItem;
    }

    // Method to calculate total order amount
    public double calculateTotalAmount() {
        return quantity * pricePerItem;
    }

    // Method to display order details
    public void displayOrderDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Item Name: " + itemName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price Per Item: $" + pricePerItem);
        System.out.println("Total Amount: $" + calculateTotalAmount());
    }
}

public class RestaurantOrderManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of orders to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Order[] orders = new Order[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Order " + (i + 1) + ":");
            System.out.print("Order ID: ");
            String orderId = scanner.nextLine();
            System.out.print("Customer Name: ");
            String customerName = scanner.nextLine();
            System.out.print("Item Name: ");
            String itemName = scanner.nextLine();
            System.out.print("Quantity: ");
            int quantity = scanner.nextInt();
            System.out.print("Price Per Item: ");
            double pricePerItem = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            orders[i] = new Order(orderId, customerName, itemName, quantity, pricePerItem);
        }

        System.out.println("\n========== RESTAURANT ORDER MANAGEMENT REPORT ==========");
        double totalRevenue = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nOrder " + (i + 1) + ":");
            orders[i].displayOrderDetails();
            totalRevenue += orders[i].calculateTotalAmount();
        }

        System.out.println("\nTotal Revenue: $" + totalRevenue);

        scanner.close();
    }
}
