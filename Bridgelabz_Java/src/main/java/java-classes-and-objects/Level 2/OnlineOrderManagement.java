/*
 * Problem: Online Order Management - Level 2
 * Industry: E-Commerce
 * Concepts: Classes, Objects, Encapsulation
 * Scenario: Create an Order class to manage online orders including order ID, customer email, product name, quantity, and unit price.
 * Methods to calculate total order value and apply discount.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.classes-and-objects.Level 2;

import java.util.Scanner;

class Order {
    // Encapsulated fields - private to protect data
    private String orderId;
    private String customerEmail;
    private String productName;
    private int quantity;
    private double unitPrice;
    private double discountPercentage;

    // Parameterized constructor
    public Order(String orderId, String customerEmail, String productName, int quantity, double unitPrice, double discountPercentage) {
        this.orderId = orderId;
        this.customerEmail = customerEmail;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.discountPercentage = discountPercentage;
    }

    // Getter methods - controlled access to encapsulated fields
    public String getOrderId() {
        return orderId;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getDiscountPercentage() {
        return discountPercentage;
    }

    // Method to calculate total order amount before discount
    public double calculateTotalAmount() {
        return quantity * unitPrice;
    }

    // Method to calculate discount amount
    public double calculateDiscountAmount() {
        return calculateTotalAmount() * (discountPercentage / 100);
    }

    // Method to calculate final amount after discount
    public double calculateFinalAmount() {
        return calculateTotalAmount() - calculateDiscountAmount();
    }

    // Method to display order details
    public void displayOrderDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Email: " + customerEmail);
        System.out.println("Product Name: " + productName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Unit Price: $" + unitPrice);
        System.out.println("Discount Percentage: " + discountPercentage + "%");
        System.out.println("Total Amount: $" + calculateTotalAmount());
        System.out.println("Discount Amount: $" + calculateDiscountAmount());
        System.out.println("Final Amount: $" + calculateFinalAmount());
    }
}

public class OnlineOrderManagement {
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
            System.out.print("Customer Email: ");
            String customerEmail = scanner.nextLine();
            System.out.print("Product Name: ");
            String productName = scanner.nextLine();
            System.out.print("Quantity: ");
            int quantity = scanner.nextInt();
            System.out.print("Unit Price: ");
            double unitPrice = scanner.nextDouble();
            System.out.print("Discount Percentage: ");
            double discountPercentage = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            orders[i] = new Order(orderId, customerEmail, productName, quantity, unitPrice, discountPercentage);
        }

        System.out.println("\n========== ONLINE ORDER MANAGEMENT REPORT ==========");
        double totalFinalAmount = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nOrder " + (i + 1) + ":");
            orders[i].displayOrderDetails();
            totalFinalAmount += orders[i].calculateFinalAmount();
        }

        System.out.println("\nTotal Final Amount for All Orders: $" + totalFinalAmount);

        scanner.close();
    }
}
