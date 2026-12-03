/*
 * Problem: Library Book Management - Access Modifiers
 * Industry: Library / Education
 * Concepts: Constructors, Access Modifiers (private, public, protected)
 * Scenario: Create a LibraryBook class with private fields and public methods.
 * Demonstrate encapsulation for book data.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.AccessModifiers;

import java.util.Scanner;

class LibraryBook {
    // Private fields - encapsulation
    private String bookId;
    private String title;
    private String author;
    private double price;
    private int quantity;

    // Public constructor - accessible from anywhere
    public LibraryBook(String bookId, String title, String author, double price, int quantity) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        this.quantity = quantity;
    }

    // Public methods - accessible from anywhere
    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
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
            System.out.println("Stock updated. New quantity for " + title + ": " + quantity);
        } else {
            System.out.println("Invalid stock update. Current quantity: " + quantity);
        }
    }

    // Method to calculate total inventory value
    public double calculateTotalValue() {
        return price * quantity;
    }

    // Public method to display book details
    public void displayBookDetails() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: $" + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Value: $" + calculateTotalValue());
    }
}

public class LibraryBookManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of books to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        LibraryBook[] books = new LibraryBook[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Book " + (i + 1) + ":");
            System.out.print("Book ID: ");
            String bookId = scanner.nextLine();
            System.out.print("Title: ");
            String title = scanner.nextLine();
            System.out.print("Author: ");
            String author = scanner.nextLine();
            System.out.print("Price: ");
            double price = scanner.nextDouble();
            System.out.print("Quantity: ");
            int quantity = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            books[i] = new LibraryBook(bookId, title, author, price, quantity);
        }

        System.out.println("\n========== LIBRARY BOOK MANAGEMENT REPORT ==========");
        double totalInventoryValue = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nBook " + (i + 1) + ":");
            books[i].displayBookDetails();
            totalInventoryValue += books[i].calculateTotalValue();
        }

        System.out.println("\nTotal Inventory Value: $" + totalInventoryValue);

        scanner.close();
    }
}
