/*
 * Problem: Library Book Management - Level 1
 * Industry: Library / Education
 * Concepts: Classes, Objects, Encapsulation
 * Scenario: Create a LibraryBook class to manage book information including title, author, ISBN, and availability status.
 * Methods to issue and return books, updating availability status accordingly.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.classes-and-objects.Level 1;

import java.util.Scanner;

class LibraryBook {
    // Encapsulated fields - private to protect data
    private String title;
    private String author;
    private String isbn;
    private boolean isAvailable;

    // Parameterized constructor
    public LibraryBook(String title, String author, String isbn, boolean isAvailable) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isAvailable = isAvailable;
    }

    // Getter methods - controlled access to encapsulated fields
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // Method to issue a book
    public void issueBook() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Book issued successfully: " + title);
        } else {
            System.out.println("Book is not available: " + title);
        }
    }

    // Method to return a book
    public void returnBook() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("Book returned successfully: " + title);
        } else {
            System.out.println("Book is already available: " + title);
        }
    }

    // Method to display book details
    public void displayBookDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
    }
}

public class LibraryBookManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of books to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        LibraryBook[] books = new LibraryBook[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Book " + (i + 1) + ":");
            System.out.print("Title: ");
            String title = scanner.nextLine();
            System.out.print("Author: ");
            String author = scanner.nextLine();
            System.out.print("ISBN: ");
            String isbn = scanner.nextLine();
            System.out.print("Is Available (true/false): ");
            boolean isAvailable = scanner.nextBoolean();
            scanner.nextLine(); // Consume newline

            books[i] = new LibraryBook(title, author, isbn, isAvailable);
        }

        System.out.println("\n========== LIBRARY BOOK MANAGEMENT REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nBook " + (i + 1) + ":");
            books[i].displayBookDetails();
        }

        // Demonstrate issue and return operations
        System.out.println("\n--- Testing Issue and Return Operations ---");
        System.out.print("Enter book index to issue (1-" + n + "): ");
        int issueIndex = scanner.nextInt() - 1;
        if (issueIndex >= 0 && issueIndex < n) {
            books[issueIndex].issueBook();
        }

        System.out.print("Enter book index to return (1-" + n + "): ");
        int returnIndex = scanner.nextInt() - 1;
        if (returnIndex >= 0 && returnIndex < n) {
            books[returnIndex].returnBook();
        }

        System.out.println("\n========== UPDATED BOOK STATUS ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nBook " + (i + 1) + ":");
            books[i].displayBookDetails();
        }

        scanner.close();
    }
}
