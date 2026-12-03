
/*
 * Problem: Volatile and Transient Keywords Demo
 * Industry: Multi-threaded Banking
 * Concepts: volatile, transient
 * Scenario: A multi-threaded banking application demonstrates volatile and transient keywords.
 * Volatile ensures visibility of changes across threads.
 * Transient prevents fields from being serialized.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.javaKeywords;

import java.util.Scanner;

// Volatile variable ensures visibility across threads
class SharedCounter {
    private volatile int count = 0; // Volatile - changes visible to all threads immediately

    public void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

// BankAccount class with transient field - renamed to avoid conflict with existing Account class
class BankAccountDemo {
    private String accountHolderName;
    private long accountNumber;
    private double balance;
    private transient String password; // Transient - not serialized

    public BankAccountDemo(String accountHolderName, long accountNumber, double balance, String password) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.password = password;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public String getPassword() {
        return password;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
    }

    public void displayAccountInfo() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        // Password is transient - not shown in serialization context
        System.out.println("Password: [TRANSIENT - not serialized]");
    }
}

public class VolatileTransientDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Demonstrate Volatile keyword with multi-threading
        SharedCounter counter = new SharedCounter();

        // Create multiple threads that increment the counter
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final Counter Value (Volatile): " + counter.getCount());

        // Demonstrate Transient keyword with BankAccountDemo
        System.out.println("\nEnter Account Details:");
        System.out.print("Account Holder Name: ");
        String name = scanner.nextLine();
        System.out.print("Account Number: ");
        long accNum = scanner.nextLong();
        System.out.print("Initial Balance: ");
        double balance = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        System.out.print("Password: ");
        String password = scanner.nextLine();

        BankAccountDemo account = new BankAccountDemo(name, accNum, balance, password);

        System.out.println("\n========== ACCOUNT INFORMATION ==========");
        account.displayAccountInfo();

        System.out.println("\nNote: Password field is transient - it will not be serialized.");
        System.out.println("Volatile keyword ensures thread visibility of shared counter.");

        scanner.close();
    }
}
