
/*
 * Implement a Shopping Cart
 * Description:
 * Use HashMap to store product prices.
 * Use LinkedHashMap to maintain the order of items added.
 * Use TreeMap to display items sorted by price.
 * Input is taken from the user.
 */

package main.java.Collections.MapInterface;

import java.util.*;
import java.util.Scanner;

class ShoppingCart {

    // HashMap stores product names as keys and their prices as values
    private HashMap<String, Double> prices = new HashMap<>();

    // LinkedHashMap maintains the order in which products are added
    private LinkedHashMap<String, Double> insertionOrder = new LinkedHashMap<>();

    // TreeMap sorts products based on their prices
    private TreeMap<String, Double> sortedByPrice = new TreeMap<>(
        Comparator.comparingDouble((String key) -> prices.get(key))
    );

    // Method to add a product and its price to the shopping cart
    public void addProduct(String product, double price) {

        // Store product details in HashMap
        prices.put(product, price);

        // Store product details while maintaining insertion order
        insertionOrder.put(product, price);

        // Store product details in TreeMap for price-based sorting
        sortedByPrice.put(product, price);
    }

    // Method to remove a product from the shopping cart
    public void removeProduct(String product) {

        // Remove product from all three collections
        prices.remove(product);
        insertionOrder.remove(product);
        sortedByPrice.remove(product);
    }

    // Method to get the price of a particular product
    public double getPrice(String product) {

        // Return product price if found, otherwise return 0.0
        return prices.getOrDefault(product, 0.0);
    }

    // Display products in the order they were added
    public void displayProductsInInsertionOrder() {
        System.out.println("Products in Insertion Order:");

        // Iterate through LinkedHashMap entries
        for (Map.Entry<String, Double> entry : insertionOrder.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    // Display products sorted by their prices
    public void displayProductsSortedByPrice() {
        System.out.println("\nProducts Sorted by Price:");

        // Iterate through TreeMap entries
        for (Map.Entry<String, Double> entry : sortedByPrice.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    // Calculate the total price of all products in the shopping cart
    public double calculateTotalPrice() {

        // Get all product prices, convert them into a DoubleStream,
        // and calculate their sum
        return prices.values().stream().mapToDouble(Double::doubleValue).sum();
    }

    public static void main(String[] args) {

        // Create Scanner object to take input from the user
        Scanner scanner = new Scanner(System.in);

        // Create ShoppingCart object
        ShoppingCart cart = new ShoppingCart();

        // Ask the user to enter the number of products
        System.out.print("Enter number of products: ");
        int n = scanner.nextInt();

        // Consume the leftover newline character
        scanner.nextLine();

        // Accept product names and prices from the user
        for (int i = 0; i < n; i++) {

            // Read product name
            System.out.print("Enter product name: ");
            String product = scanner.nextLine();

            // Read product price
            System.out.print("Enter price: ");
            double price = scanner.nextDouble();
            scanner.nextLine();

            // Add product to the shopping cart
            cart.addProduct(product, price);
        }

        // Display products in the order they were added
        cart.displayProductsInInsertionOrder();

        // Display products sorted by price
        cart.displayProductsSortedByPrice();

        // Calculate and display the total shopping cart price
        System.out.println("\nTotal Price: " + cart.calculateTotalPrice());

        // Ask the user for a product to remove
        System.out.print("\nEnter product name to remove: ");
        String removeProduct = scanner.nextLine();

        // Remove the selected product from the cart
        cart.removeProduct(removeProduct);

        // Display updated cart after removing the product
        System.out.println("\nAfter removing " + removeProduct + ":");
        cart.displayProductsInInsertionOrder();

        // Close Scanner
        scanner.close();
    }
}
