/*
 * Problem: Inventory Management System - Hierarchical Inheritance
 * Industry: Inventory / Warehouse
 * Concepts: Inheritance, Polymorphism, Method Overriding
 * Scenario: Create an Item class as parent and derive Electronics, Clothing, and Grocery classes.
 * Each item type has different attributes and pricing methods.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.inheritance.HierarchicalInheritance;

import java.util.Scanner;

class Item {
    protected String itemId;
    protected String itemName;
    protected double price;
    protected int quantity;

    public Item(String itemId, String itemName, double price, int quantity) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    public double calculateTotalValue() {
        return price * quantity;
    }

    public void displayItemDetails() {
        System.out.println("Item ID: " + itemId);
        System.out.println("Item Name: " + itemName);
        System.out.println("Price: $" + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Value: $" + calculateTotalValue());
    }
}

class Electronics extends Item {
    private String brand;
    private int warrantyMonths;

    public Electronics(String itemId, String itemName, double price, int quantity, String brand, int warrantyMonths) {
        super(itemId, itemName, price, quantity);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public void displayItemDetails() {
        super.displayItemDetails();
        System.out.println("Brand: " + brand);
        System.out.println("Warranty Months: " + warrantyMonths);
    }
}

class Clothing extends Item {
    private String size;
    private String color;

    public Clothing(String itemId, String itemName, double price, int quantity, String size, String color) {
        super(itemId, itemName, price, quantity);
        this.size = size;
        this.color = color;
    }

    @Override
    public void displayItemDetails() {
        super.displayItemDetails();
        System.out.println("Size: " + size);
        System.out.println("Color: " + color);
    }
}

class Grocery extends Item {
    private String expiryDate;
    private String category;

    public Grocery(String itemId, String itemName, double price, int quantity, String expiryDate, String category) {
        super(itemId, itemName, price, quantity);
        this.expiryDate = expiryDate;
        this.category = category;
    }

    @Override
    public void displayItemDetails() {
        super.displayItemDetails();
        System.out.println("Expiry Date: " + expiryDate);
        System.out.println("Category: " + category);
    }
}

public class InventoryManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of items to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Item[] items = new Item[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Item " + (i + 1) + ":");
            System.out.print("Item ID: ");
            String itemId = scanner.nextLine();
            System.out.print("Item Name: ");
            String itemName = scanner.nextLine();
            System.out.print("Price: ");
            double price = scanner.nextDouble();
            System.out.print("Quantity: ");
            int quantity = scanner.nextInt();
            System.out.print("Item Type (1=Electronics, 2=Clothing, 3=Grocery): ");
            int type = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (type == 1) {
                System.out.print("Brand: ");
                String brand = scanner.nextLine();
                System.out.print("Warranty Months: ");
                int warrantyMonths = scanner.nextInt();
                scanner.nextLine();
                items[i] = new Electronics(itemId, itemName, price, quantity, brand, warrantyMonths);
            } else if (type == 2) {
                System.out.print("Size: ");
                String size = scanner.nextLine();
                System.out.print("Color: ");
                String color = scanner.nextLine();
                items[i] = new Clothing(itemId, itemName, price, quantity, size, color);
            } else if (type == 3) {
                System.out.print("Expiry Date: ");
                String expiryDate = scanner.nextLine();
                System.out.print("Category: ");
                String category = scanner.nextLine();
                items[i] = new Grocery(itemId, itemName, price, quantity, expiryDate, category);
            } else {
                items[i] = new Item(itemId, itemName, price, quantity);
            }
        }

        System.out.println("\n========== INVENTORY MANAGEMENT SYSTEM REPORT ==========");
        double totalValue = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nItem " + (i + 1) + ":");
            items[i].displayItemDetails();
            totalValue += items[i].calculateTotalValue();
        }

        System.out.println("\nTotal Inventory Value: $" + totalValue);

        scanner.close();
    }
}
