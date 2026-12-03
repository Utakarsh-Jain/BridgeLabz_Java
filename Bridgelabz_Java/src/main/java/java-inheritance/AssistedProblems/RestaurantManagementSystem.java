/*
 * Problem: Restaurant Management System - Hierarchical Inheritance
 * Industry: Hospitality / Restaurant
 * Concepts: Inheritance, Polymorphism, Method Overriding
 * Scenario: Create a MenuItem class as parent and derive Appetizer, MainCourse, and Dessert classes.
 * Each item type has different pricing and preparation time.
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

    public double calculateTotalPrice() {
        return price * quantity;
    }

    public void displayItemDetails() {
        System.out.println("Item ID: " + itemId);
        System.out.println("Item Name: " + itemName);
        System.out.println("Price: $" + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: $" + calculateTotalPrice());
    }
}

class Appetizer extends Item {
    private String spiceLevel;
    private boolean isVegetarian;

    public Appetizer(String itemId, String itemName, double price, int quantity, String spiceLevel, boolean isVegetarian) {
        super(itemId, itemName, price, quantity);
        this.spiceLevel = spiceLevel;
        this.isVegetarian = isVegetarian;
    }

    @Override
    public void displayItemDetails() {
        super.displayItemDetails();
        System.out.println("Spice Level: " + spiceLevel);
        System.out.println("Is Vegetarian: " + isVegetarian);
    }
}

class MainCourse extends Item {
    private String proteinType;
    private String sideDish;

    public MainCourse(String itemId, String itemName, double price, int quantity, String proteinType, String sideDish) {
        super(itemId, itemName, price, quantity);
        this.proteinType = proteinType;
        this.sideDish = sideDish;
    }

    @Override
    public void displayItemDetails() {
        super.displayItemDetails();
        System.out.println("Protein Type: " + proteinType);
        System.out.println("Side Dish: " + sideDish);
    }
}

class Dessert extends Item {
    private String flavor;
    private boolean hasGluten;

    public Dessert(String itemId, String itemName, double price, int quantity, String flavor, boolean hasGluten) {
        super(itemId, itemName, price, quantity);
        this.flavor = flavor;
        this.hasGluten = hasGluten;
    }

    @Override
    public void displayItemDetails() {
        super.displayItemDetails();
        System.out.println("Flavor: " + flavor);
        System.out.println("Has Gluten: " + hasGluten);
    }
}

public class RestaurantManagementSystem {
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
            System.out.print("Item Type (1=Appetizer, 2=MainCourse, 3=Dessert): ");
            int type = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (type == 1) {
                System.out.print("Spice Level: ");
                String spiceLevel = scanner.nextLine();
                System.out.print("Is Vegetarian (true/false): ");
                boolean isVegetarian = scanner.nextBoolean();
                scanner.nextLine();
                items[i] = new Appetizer(itemId, itemName, price, quantity, spiceLevel, isVegetarian);
            } else if (type == 2) {
                System.out.print("Protein Type: ");
                String proteinType = scanner.nextLine();
                System.out.print("Side Dish: ");
                String sideDish = scanner.nextLine();
                items[i] = new MainCourse(itemId, itemName, price, quantity, proteinType, sideDish);
            } else if (type == 3) {
                System.out.print("Flavor: ");
                String flavor = scanner.nextLine();
                System.out.print("Has Gluten (true/false): ");
                boolean hasGluten = scanner.nextBoolean();
                scanner.nextLine();
                items[i] = new Dessert(itemId, itemName, price, quantity, flavor, hasGluten);
            } else {
                items[i] = new Item(itemId, itemName, price, quantity);
            }
        }

        System.out.println("\n========== RESTAURANT MANAGEMENT SYSTEM REPORT ==========");
        double totalValue = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nItem " + (i + 1) + ":");
            items[i].displayItemDetails();
            totalValue += items[i].calculateTotalPrice();
        }

        System.out.println("\nTotal Inventory Value: $" + totalValue);

        scanner.close();
    }
}
