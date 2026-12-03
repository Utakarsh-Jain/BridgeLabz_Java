/*
 * Problem: Product Inventory Management - Access Modifiers
 * Industry: Retail / Inventory
 * Concepts: Constructors, Access Modifiers (private, public, protected)
 * Scenario: Create a Product class with private fields and public methods.
 * Demonstrate encapsulation and access control for product data.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.AccessModifiers;

import java.util.Scanner;

class Product {
    // Private fields - encapsulation
    private String productId;
    private String productName;
    private double price;
    private int quantity;

    // Public constructor - accessible from anywhere
    public Product(String productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Public methods - accessible from anywhere
    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    // Public method to update stock
    public void updateStock(int quantityChange) {
        if (quantity + quantityChange >= 0) {
            quantity += quantityChange;
            System.out.println("Stock updated. New quantity for " + productName + ": " + quantity);
        } else {
            System.out.println("Invalid stock update. Current quantity: " + quantity);
        }
    }

    // Method to calculate total inventory value
    public double calculateTotalValue() {
        return price * quantity;
    }

    // Public method to display product details
    public void displayProductDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: $" + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Value: $" + calculateTotalValue());
    }
}

public class ProductInventoryManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of products to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Product[] products = new Product[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Product " + (i + 1) + ":");
            System.out.print("Product ID: ");
            String productId = scanner.nextLine();
            System.out.print("Product Name: ");
            String productName = scanner.nextLine();
            System.out.print("Price: ");
            double price = scanner.nextDouble();
            System.out.print("Quantity: ");
            int quantity = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            products[i] = new Product(productId, productName, price, quantity);
        }

        System.out.println("\n========== PRODUCT INVENTORY MANAGEMENT REPORT ==========");
        double totalInventoryValue = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nProduct " + (i + 1) + ":");
            products[i].displayProductDetails();
            totalInventoryValue += products[i].calculateTotalValue();
        }

        System.out.println("\nTotal Inventory Value: $" + totalInventoryValue);

        scanner.close();
    }
}
