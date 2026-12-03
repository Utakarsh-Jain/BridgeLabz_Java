
/*
Problem 1: Smart Banking – Transaction Risk Classification
Industry: Banking
Difficulty: Easy
Functional concepts: Predicate, Function, Consumer, Lambda Expressions
Scenario: A banking institution wants to introduce a transaction monitoring system that automatically identifies suspicious transactions before processing them.
All inputs are taken from the user.
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

// Data model: Transaction ID; Account Holder; Transaction Amount; Transaction Type (CREDIT / DEBIT); Account Balance
class Transaction {
    private final String transactionId;
    private final String accountHolder;
    private final double amount;
    private final String transactionType; // CREDIT or DEBIT
    private final double accountBalance;

    public Transaction(String transactionId, String accountHolder, double amount,
                       String transactionType, double accountBalance) {
        this.transactionId = transactionId;
        this.accountHolder = accountHolder;
        this.amount = amount;
        this.transactionType = transactionType;
        this.accountBalance = accountBalance;
    }

    public String getTransactionId() { return transactionId; }
    public String getAccountHolder() { return accountHolder; }
    public double getAmount() { return amount; }
    public String getTransactionType() { return transactionType; }
    public double getAccountBalance() { return accountBalance; }

    @Override
    public String toString() {
        return "Transaction ID: " + transactionId + " | Holder: " + accountHolder +
               " | Amount: " + amount + " | Type: " + transactionType +
               " | Balance: " + accountBalance;
    }
}

public class TransactionRiskClassifier {

    // Predicate: A transaction is suspicious if its amount exceeds 50,000,
    // OR exceeds 80% of the available account balance,
    // OR a DEBIT transaction would result in a negative account balance.
    public static final Predicate<Transaction> IS_SUSPICIOUS = txn ->
        txn.getAmount() > 50000 ||
        txn.getAmount() > 0.8 * txn.getAccountBalance() ||
        ("DEBIT".equalsIgnoreCase(txn.getTransactionType()) &&
         (txn.getAccountBalance() - txn.getAmount()) < 0);

    // Function: Classify transactions: below 10,000 → LOW; 10,000–50,000 → MEDIUM; above 50,000 → HIGH
    public static final Function<Transaction, String> RISK_CLASSIFIER = txn -> {
        double amount = txn.getAmount();
        if (amount < 10000) {
            return "LOW";
        } else if (amount <= 50000) {
            return "MEDIUM";
        } else {
            return "HIGH";
        }
    };

    // Consumer: Print suspicious transaction details
    public static final Consumer<Transaction> PRINT_SUSPICIOUS = txn ->
        System.out.println("Transaction ID: " + txn.getTransactionId() +
                           " | Holder: " + txn.getAccountHolder() +
                           " | Amount: " + txn.getAmount() +
                           " | Risk Level: " + RISK_CLASSIFIER.apply(txn) +
                           " | Status: SUSPICIOUS");

    // Validates transaction constraints
    public static boolean isValid(Transaction txn) {
        if (txn.getTransactionId() == null || txn.getTransactionId().trim().isEmpty()) {
            System.out.println("Error: Transaction ID cannot be empty.");
            return false;
        }
        if (txn.getAmount() <= 0) {
            System.out.println("Error: Transaction amount must be greater than zero.");
            return false;
        }
        if (txn.getAccountBalance() < 0) {
            System.out.println("Error: Account balance cannot be negative.");
            return false;
        }
        if (!"CREDIT".equalsIgnoreCase(txn.getTransactionType()) &&
            !"DEBIT".equalsIgnoreCase(txn.getTransactionType())) {
            System.out.println("Error: Invalid transaction type. Must be CREDIT or DEBIT.");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Process a list of at least 10 transactions - input from user
        List<Transaction> transactions = new ArrayList<>();

        System.out.print("Enter number of transactions (minimum 10): ");
        int numTransactions = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < numTransactions; i++) {
            System.out.println("\nTransaction " + (i + 1) + ":");
            System.out.print("Enter Transaction ID: ");
            String txnId = scanner.nextLine();
            System.out.print("Enter Account Holder Name: ");
            String holder = scanner.nextLine();
            System.out.print("Enter Transaction Amount: ");
            double amount = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Enter Transaction Type (CREDIT/DEBIT): ");
            String type = scanner.nextLine();
            System.out.print("Enter Account Balance: ");
            double balance = scanner.nextDouble();
            scanner.nextLine();

            transactions.add(new Transaction(txnId, holder, amount, type, balance));
        }

        System.out.println("\n========== SMART BANKING – TRANSACTION RISK CLASSIFICATION ==========");
        System.out.println();

        // Track unique transaction IDs
        java.util.Set<String> seenIds = new java.util.HashSet<>();

        for (Transaction txn : transactions) {
            if (!isValid(txn)) {
                continue;
            }
            if (!seenIds.add(txn.getTransactionId())) {
                System.out.println("Warning: Duplicate transaction ID " + txn.getTransactionId() + ". Skipping.");
                continue;
            }

            String riskLevel = RISK_CLASSIFIER.apply(txn);
            boolean suspicious = IS_SUSPICIOUS.test(txn);

            System.out.println("Transaction ID: " + txn.getTransactionId());
            System.out.println("Holder: " + txn.getAccountHolder());
            System.out.println("Amount: " + txn.getAmount());
            System.out.println("Risk Level: " + riskLevel);
            System.out.println("Status: " + (suspicious ? "SUSPICIOUS" : "NORMAL"));
            System.out.println();

            if (suspicious) {
                PRINT_SUSPICIOUS.accept(txn);
            }
        }

        System.out.println("=====================================================================");
        scanner.close();
    }
}
