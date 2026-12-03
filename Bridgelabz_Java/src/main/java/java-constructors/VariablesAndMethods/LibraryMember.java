/*
 * Problem: Library Member Management - Variables and Methods
 * Industry: Library / Education
 * Concepts: Constructors, Instance Variables, Methods
 * Scenario: Create a LibraryMember class to manage library member information including member ID, name, membership type, and books borrowed.
 * Methods to calculate late fees and display member details.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.VariablesAndMethods;

import java.util.Scanner;

class LibraryMember {
    // Instance variables
    private String memberId;
    private String memberName;
    private String membershipType;
    private int booksBorrowed;
    private double lateFeePerBook;

    // Constructor
    public LibraryMember(String memberId, String memberName, String membershipType, int booksBorrowed, double lateFeePerBook) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.membershipType = membershipType;
        this.booksBorrowed = booksBorrowed;
        this.lateFeePerBook = lateFeePerBook;
    }

    // Instance method to calculate late fees
    public double calculateLateFees() {
        return booksBorrowed * lateFeePerBook;
    }

    // Instance method to display member details
    public void displayMemberDetails() {
        System.out.println("Member ID: " + memberId);
        System.out.println("Name: " + memberName);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Books Borrowed: " + booksBorrowed);
        System.out.println("Late Fee Per Book: $" + lateFeePerBook);
        System.out.println("Total Late Fees: $" + calculateLateFees());
    }
}

public class LibraryMember {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of library members to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        LibraryMember[] members = new LibraryMember[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Member " + (i + 1) + ":");
            System.out.print("Member ID: ");
            String memberId = scanner.nextLine();
            System.out.print("Member Name: ");
            String memberName = scanner.nextLine();
            System.out.print("Membership Type: ");
            String membershipType = scanner.nextLine();
            System.out.print("Books Borrowed: ");
            int booksBorrowed = scanner.nextInt();
            System.out.print("Late Fee Per Book: ");
            double lateFeePerBook = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            members[i] = new LibraryMember(memberId, memberName, membershipType, booksBorrowed, lateFeePerBook);
        }

        System.out.println("\n========== LIBRARY MEMBER MANAGEMENT REPORT ==========");
        double totalLateFees = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nMember " + (i + 1) + ":");
            members[i].displayMemberDetails();
            totalLateFees += members[i].calculateLateFees();
        }

        System.out.println("\nTotal Late Fees for All Members: $" + totalLateFees);

        scanner.close();
    }
}
