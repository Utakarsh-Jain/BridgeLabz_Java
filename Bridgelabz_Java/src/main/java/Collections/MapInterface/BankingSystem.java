
/*
 * Implement a Banking System
 * Description:
 * HashMap stores customer accounts (AccountNumber -> Balance).
 * TreeMap sorts customers by balance.
 * Queue processes withdrawal requests.
 * Input is taken from the user.
 *
 * Concepts: HashMap, TreeMap, Queue, LinkedList, Scanner
 */

package main.java.Collections.MapInterface;

import java.util.*;
import java.util.Scanner;

class BankingSystem {
    // HashMap stores account number -> balance mapping (O(1) access)
    private HashMap<String, Double> accounts = new HashMap<>();
    // TreeMap stores accounts sorted by balance (natural ordering by key)
    private TreeMap<String, Double> sortedAccounts = new TreeMap<>();
    // Queue holds withdrawal requests in FIFO order
    private Queue<WithdrawalRequest> withdrawalQueue = new LinkedList<>();

    // Inner class to represent a withdrawal request
    static class WithdrawalRequest {
        String accountNumber; // Account number to withdraw from
        double amount;        // Amount to withdraw

        WithdrawalRequest(String accountNumber, double amount) {
            this.accountNumber = accountNumber;
            this.amount = amount;
        }
    }

    // Adds a new account with initial balance to both HashMap and TreeMap
    public void addAccount(String accountNumber, double balance) {
        accounts.put(accountNumber, balance);           // Store in HashMap for fast lookup
        sortedAccounts.put(accountNumber, balance);     // Store in TreeMap for sorted access
    }

    // Displays all accounts sorted by balance using TreeMap
    public void displayAccountsSortedByBalance() {
        System.out.println("Accounts Sorted by Balance:");
        // Iterate over TreeMap entries (sorted by key naturally)
        for (Map.Entry<String, Double> entry : sortedAccounts.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    // Adds a withdrawal request to the queue
    public void requestWithdrawal(String accountNumber, double amount) {
        withdrawalQueue.offer(new WithdrawalRequest(accountNumber, amount));
        System.out.println("Withdrawal request added for account " + accountNumber);
    }

    // Processes all pending withdrawals from the queue
    public void processWithdrawals() {
        System.out.println("\nProcessing Withdrawals:");
        // Process requests in FIFO order until queue is empty
        while (!withdrawalQueue.isEmpty()) {
            WithdrawalRequest request = withdrawalQueue.poll(); // Remove and return head of queue
            String accountNumber = request.accountNumber;
            double amount = request.amount;

            if (accounts.containsKey(accountNumber)) { // Check if account exists
                double currentBalance = accounts.get(accountNumber); // Get current balance

                if (currentBalance >= amount) { // Check sufficient funds
                    double newBalance = currentBalance - amount; // Calculate new balance
                    accounts.put(accountNumber, newBalance);     // Update HashMap
                    sortedAccounts.put(accountNumber, newBalance); // Update TreeMap
                    System.out.println("Withdrawn " + amount + " from account " + accountNumber);
                } else {
                    System.out.println("Insufficient funds for account " + accountNumber);
                }
            } else {
                System.out.println("Account " + accountNumber + " not found");
            }
        }
    }

    // Main method: takes user input for accounts and withdrawals, processes them
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankingSystem bank = new BankingSystem();

        System.out.print("Enter number of accounts: ");
        int numAccounts = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        // Read account details from user
        for (int i = 0; i < numAccounts; i++) {
            System.out.print("Enter account number: ");
            String accNum = scanner.nextLine();
            System.out.print("Enter balance: ");
            double balance = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
            bank.addAccount(accNum, balance);
        }

        bank.displayAccountsSortedByBalance();

        System.out.print("Enter number of withdrawal requests: ");
        int numWithdrawals = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        // Read withdrawal requests from user
        for (int i = 0; i < numWithdrawals; i++) {
            System.out.print("Enter account number: ");
            String accNum = scanner.nextLine();
            System.out.print("Enter withdrawal amount: ");
            double amount = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
            bank.requestWithdrawal(accNum, amount);
        }

        bank.processWithdrawals(); // Process all queued withdrawals

        System.out.println("\nAfter withdrawals:");
        bank.displayAccountsSortedByBalance();

        scanner.close(); // Release scanner resources
    }
}
