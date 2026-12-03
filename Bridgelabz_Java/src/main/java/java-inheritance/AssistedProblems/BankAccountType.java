/*
 * Problem: Bank Account Hierarchy - Hierarchical Inheritance
 * Industry: Banking / Finance
 * Concepts: Hierarchical Inheritance
 * Scenario: Create a BankAccount class as parent and derive SavingsAccount, CurrentAccount, and FixedDeposit classes.
 * Each account type has different interest calculation methods.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.inheritance.HierarchicalInheritance;

import java.util.Scanner;

class BankAccount {
    protected String accountNumber;
    protected String accountHolderName;
    protected double balance;

    public BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public double calculateInterest() {
        return balance * 0.03;
    }

    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance: $" + balance);
        System.out.println("Interest: $" + calculateInterest());
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolderName, double balance, double interestRate) {
        super(accountNumber, accountHolderName, balance);
        this.interestRate = interestRate;
    }

    @Override
    public double calculateInterest() {
        return balance * (interestRate / 100);
    }

    @Override
    public void displayAccountDetails() {
        super.displayAccountDetails();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

class CurrentAccount extends BankAccount {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, String accountHolderName, double balance, double overdraftLimit) {
        super(accountNumber, accountHolderName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public double calculateInterest() {
        return balance * 0.02;
    }

    @Override
    public void displayAccountDetails() {
        super.displayAccountDetails();
        System.out.println("Overdraft Limit: $" + overdraftLimit);
    }
}

class FixedDeposit extends BankAccount {
    private int tenureMonths;
    private double interestRate;

    public FixedDeposit(String accountNumber, String accountHolderName, double balance, int tenureMonths, double interestRate) {
        super(accountNumber, accountHolderName, balance);
        this.tenureMonths = tenureMonths;
        this.interestRate = interestRate;
    }

    @Override
    public double calculateInterest() {
        return balance * (interestRate / 100) * (tenureMonths / 12.0);
    }

    @Override
    public void displayAccountDetails() {
        super.displayAccountDetails();
        System.out.println("Tenure Months: " + tenureMonths);
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

public class BankAccountType {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of accounts to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        BankAccount[] accounts = new BankAccount[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Account " + (i + 1) + ":");
            System.out.print("Account Number: ");
            String accountNumber = scanner.nextLine();
            System.out.print("Account Holder Name: ");
            String accountHolderName = scanner.nextLine();
            System.out.print("Balance: ");
            double balance = scanner.nextDouble();
            System.out.print("Account Type (1=Savings, 2=Current, 3=FixedDeposit): ");
            int type = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (type == 1) {
                System.out.print("Interest Rate (%): ");
                double interestRate = scanner.nextDouble();
                scanner.nextLine();
                accounts[i] = new SavingsAccount(accountNumber, accountHolderName, balance, interestRate);
            } else if (type == 2) {
                System.out.print("Overdraft Limit: ");
                double overdraftLimit = scanner.nextDouble();
                scanner.nextLine();
                accounts[i] = new CurrentAccount(accountNumber, accountHolderName, balance, overdraftLimit);
            } else if (type == 3) {
                System.out.print("Tenure Months: ");
                int tenureMonths = scanner.nextInt();
                System.out.print("Interest Rate (%): ");
                double interestRate = scanner.nextDouble();
                scanner.nextLine();
                accounts[i] = new FixedDeposit(accountNumber, accountHolderName, balance, tenureMonths, interestRate);
            } else {
                accounts[i] = new BankAccount(accountNumber, accountHolderName, balance);
            }
        }

        System.out.println("\n========== BANK ACCOUNT HIERARCHY REPORT ==========");
        double totalInterest = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nAccount " + (i + 1) + ":");
            accounts[i].displayAccountDetails();
            totalInterest += accounts[i].calculateInterest();
        }

        System.out.println("\nTotal Interest for All Accounts: $" + totalInterest);

        scanner.close();
    }
}
