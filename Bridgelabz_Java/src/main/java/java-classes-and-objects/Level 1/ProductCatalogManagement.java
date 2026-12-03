/*
 * Problem: Product Catalog Management - Level 1
 * Industry: E-Commerce / Retail
 * Concepts: Classes, Objects, Encapsulation
 * Scenario: Create a Product class to manage product information including product ID, name, price, and quantity.
 * Methods to update stock and calculate total value of inventory.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.classes-and-objects.Level 1;

import java.util.Scanner;

class Product {
    // Encapsulated fields - private to protect data
    private String productId;
    private String productName;
    private double price;
    private int quantity;

    // Parameterized constructor
    public Product(String productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Getter methods - controlled access to encapsulated fields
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

    // Method to update stock
    public void updateStock(int quantityChange) {
        quantity += quantityChange;
        System.out.println("Stock updated. New quantity for " + productName + ": " + quantity);
    }

    // Method to calculate total value of inventory
    public double calculateTotalValue() {
        return price * quantity;
    }

    // Method to display product details
    public void displayProductDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: $" + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Value: $" + calculateTotalValue());
    }
}

public class ProductCatalogManagement {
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

        System.out.println("\n========== PRODUCT CATALOG REPORT ==========");
        double totalInventoryValue = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nProduct " + (i + 1) + ":");
            products[i].displayProductDetails();
            totalInventoryValue += products[i].calculateTotalValue();
        }

        System.out.println("\nTotal Inventory Value: $" + totalInventoryValue);

        // Demonstrate stock update
        System.out.print("\nEnter product index to update stock (1-" + n + "): ");
        int index = scanner.nextInt() - 1;
        if (index >= 0 && index < n) {
            System.out.print("Enter quantity change (positive for add, negative for remove): ");
            int quantityChange = scanner.nextInt();
            products[index].updateStock(quantityChange);
            System.out.println("Updated Value: $" + products[index].calculateTotalValue());
        }

        scanner.close();
    }
}
