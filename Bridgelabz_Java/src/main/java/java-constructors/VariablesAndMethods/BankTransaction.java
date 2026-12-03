/*
 * Problem: Bank Transaction Management - Variables and Methods
 * Industry: Banking / Finance
 * Concepts: Constructors, Instance Variables, Methods
 * Scenario: Create a BankTransaction class to manage transaction details including transaction ID, account number, type, and amount.
 * Methods to calculate fee and display transaction details.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.VariablesAndMethods;

import java.util.Scanner;

class BankTransaction {
    // Instance variables
    private String transactionId;
    private String accountNumber;
    private String transactionType;
    private double amount;

    // Constructor
    public BankTransaction(String transactionId, String accountNumber, String transactionType, double amount) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
    }

    // Instance method to calculate transaction fee (1% of amount)
    public double calculateFee() {
        return amount * 0.01;
    }

    // Instance method to display transaction details
    public void displayTransactionDetails() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Transaction Type: " + transactionType);
        System.out.println("Amount: $" + amount);
        System.out.println("Transaction Fee: $" + calculateFee());
        System.out.println("Net Amount: $" + (amount - calculateFee()));
    }
}

public class BankTransaction {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of transactions to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        BankTransaction[] transactions = new BankTransaction[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Transaction " + (i + 1) + ":");
            System.out.print("Transaction ID: ");
            String transactionId = scanner.nextLine();
            System.out.print("Account Number: ");
            String accountNumber = scanner.nextLine();
            System.out.print("Transaction Type (Deposit/Withdrawal): ");
            String transactionType = scanner.nextLine();
            System.out.print("Amount: ");
            double amount = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            transactions[i] = new BankTransaction(transactionId, accountNumber, transactionType, amount);
        }

        System.out.println("\n========== BANK TRANSACTION MANAGEMENT REPORT ==========");
        double totalAmount = 0;
        double totalFees = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nTransaction " + (i + 1) + ":");
            transactions[i].displayTransactionDetails();
            totalAmount += transactions[i].getAmount();
            totalFees += transactions[i].calculateFee();
        }

        System.out.println("\nTotal Transaction Amount: $" + totalAmount);
        System.out.println("Total Transaction Fees: $" + totalFees);

        scanner.close();
    }
}
