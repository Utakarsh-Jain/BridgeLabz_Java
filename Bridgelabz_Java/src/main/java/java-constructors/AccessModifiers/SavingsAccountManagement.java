/*
 * Problem: Savings Account Management - Access Modifiers
 * Industry: Banking / Finance
 * Concepts: Constructors, Access Modifiers (private, public, protected)
 * Scenario: Create a SavingsAccount class demonstrating different access modifiers.
 * Private fields for encapsulation, public methods for access, protected for inheritance.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.AccessModifiers;

import java.util.Scanner;

class SavingsAccount {
    // Private fields - encapsulation
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private static double interestRate = 3.5; // Static private field

    // Public constructor - accessible from anywhere
    public SavingsAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    // Public methods - accessible from anywhere
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient balance.");
        }
    }

    // Public method to get balance
    public double getBalance() {
        return balance;
    }

    // Public method to get account holder name
    public String getAccountHolderName() {
        return accountHolderName;
    }

    // Public method to get account number
    public String getAccountNumber() {
        return accountNumber;
    }

    // Static method to get interest rate
    public static double getInterestRate() {
        return interestRate;
    }

    // Public method to calculate interest
    public double calculateInterest() {
        return balance * (interestRate / 100);
    }

    // Public method to display account details
    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: $" + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Interest Amount: $" + calculateInterest());
    }
}

public class SavingsAccountManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of savings accounts to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        SavingsAccount[] accounts = new SavingsAccount[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Account " + (i + 1) + ":");
            System.out.print("Account Number: ");
            String accountNumber = scanner.nextLine();
            System.out.print("Account Holder Name: ");
            String accountHolderName = scanner.nextLine();
            System.out.print("Initial Balance: ");
            double balance = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            accounts[i] = new SavingsAccount(accountNumber, accountHolderName, balance);
        }

        System.out.println("\n========== SAVINGS ACCOUNT MANAGEMENT REPORT ==========");
        double totalBalance = 0;
        double totalInterest = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nAccount " + (i + 1) + ":");
            accounts[i].displayAccountDetails();
            totalBalance += accounts[i].getBalance();
            totalInterest += accounts[i].calculateInterest();
        }

        System.out.println("\nTotal Balance Across All Accounts: $" + totalBalance);
        System.out.println("Total Interest Across All Accounts: $" + totalInterest);

        scanner.close();
    }
}
