
/*
 * Problem: Static and Final Keywords Demo
 * Industry: Banking / Finance
 * Concepts: static, final, static block, final method, final class
 * Scenario: A banking system demonstrates static and final keywords.
 * Static variables and methods are shared across all instances.
 * Final variables cannot be changed once assigned.
 * Final methods cannot be overridden.
 * Final classes cannot be extended.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.javaKeywords;

import java.util.Scanner;

// Final class - cannot be extended
final class BankConstants {
    // Static final variables - constants shared across all instances
    public static final String BANK_NAME = "State Bank of India";
    public static final double MINIMUM_BALANCE = 1000.0;
    public static final double INTEREST_RATE = 4.5;

    // Static block - executed once when class is loaded
    static {
        System.out.println("Initializing " + BANK_NAME + " Banking System...");
        System.out.println("Minimum Balance Required: " + MINIMUM_BALANCE);
        System.out.println("Current Interest Rate: " + INTEREST_RATE + "%");
        System.out.println("----------------------------------------");
    }

    // Static method - can be called without creating an object
    public static String getBankName() {
        return BANK_NAME;
    }
}

class Account {
    // Instance variables
    private String accountHolderName;
    private final long accountNumber; // Final variable - cannot be changed once assigned
    private double balance;

    // Static variable - shared across all Account instances
    private static int totalAccounts = 0;

    // Parameterized constructor using 'this' keyword
    public Account(String accountHolderName, long accountNumber, double balance) {
        this.accountHolderName = accountHolderName; // 'this' resolves ambiguity
        this.accountNumber = accountNumber;           // 'this' resolves ambiguity
        this.balance = balance;
        totalAccounts++; // Increment static counter
    }

    // Static method - can be called without creating an object
    public static int getTotalAccounts() {
        return totalAccounts;
    }

    // Final method - cannot be overridden by subclasses
    public final void displayAccountInfo() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Bank: " + BankConstants.BANK_NAME);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient balance.");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class StaticFinalDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Call static method without creating object
        System.out.println("Welcome to " + BankConstants.getBankName());
        System.out.println("Total Accounts Initially: " + Account.getTotalAccounts());

        System.out.print("\nEnter number of accounts to create: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Account[] accounts = new Account[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Account " + (i + 1) + ":");
            System.out.print("Account Holder Name: ");
            String name = scanner.nextLine();
            System.out.print("Account Number: ");
            long accNum = scanner.nextLong();
            System.out.print("Initial Balance: ");
            double balance = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            accounts[i] = new Account(name, accNum, balance);
        }

        System.out.println("\n========== ACCOUNT SUMMARY ==========");
        for (int i = 0; i < n; i++) {
            accounts[i].displayAccountInfo(); // Final method - cannot be overridden
            System.out.println();
        }

        System.out.println("Total Accounts Created: " + Account.getTotalAccounts());

        scanner.close();
    }
}
