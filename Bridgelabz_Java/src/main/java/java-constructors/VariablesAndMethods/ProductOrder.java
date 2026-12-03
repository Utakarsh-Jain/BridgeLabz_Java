/*
 * Problem: Product Order Management - Variables and Methods
 * Industry: E-Commerce / Retail
 * Concepts: Constructors, Instance Variables, Methods
 * Scenario: Create a ProductOrder class to manage product order details including order ID, product name, quantity, and unit price.
 * Methods to calculate total order value and discount.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.VariablesAndMethods;

import java.util.Scanner;

class ProductOrder {
    // Instance variables
    private String orderId;
    private String productName;
    private int quantity;
    private double unitPrice;
    private double discountPercentage;

    // Constructor
    public ProductOrder(String orderId, String productName, int quantity, double unitPrice, double discountPercentage) {
        this.orderId = orderId;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.discountPercentage = discountPercentage;
    }

    // Instance method to calculate total order amount
    public double calculateTotalAmount() {
        return quantity * unitPrice;
    }

    // Instance method to calculate discount amount
    public double calculateDiscountAmount() {
        return calculateTotalAmount() * (discountPercentage / 100);
    }

    // Instance method to calculate final amount
    public double calculateFinalAmount() {
        return calculateTotalAmount() - calculateDiscountAmount();
    }

    // Instance method to display order details
    public void displayOrderDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Product Name: " + productName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Unit Price: $" + unitPrice);
        System.out.println("Discount Percentage: " + discountPercentage + "%");
        System.out.println("Total Amount: $" + calculateTotalAmount());
        System.out.println("Discount Amount: $" + calculateDiscountAmount());
        System.out.println("Final Amount: $" + calculateFinalAmount());
    }
}

public class ProductOrder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of product orders to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        ProductOrder[] orders = new ProductOrder[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Order " + (i + 1) + ":");
            System.out.print("Order ID: ");
            String orderId = scanner.nextLine();
            System.out.print("Product Name: ");
            String productName = scanner.nextLine();
            System.out.print("Quantity: ");
            int quantity = scanner.nextInt();
            System.out.print("Unit Price: ");
            double unitPrice = scanner.nextDouble();
            System.out.print("Discount Percentage: ");
            double discountPercentage = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            orders[i] = new ProductOrder(orderId, productName, quantity, unitPrice, discountPercentage);
        }

        System.out.println("\n========== PRODUCT ORDER MANAGEMENT REPORT ==========");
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
