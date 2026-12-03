
/*
Problem 9: Global Banking Transaction Audit & Time Zone Management
Difficulty: Hard | Concepts: Instant, ZonedDateTime, ZoneId, Duration, Comparator, Collections
Scenario: A multinational bank normalizes transaction timestamps to instants for chronological auditing.
*/

import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.LocalDateTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

// Represents a single bank transaction with local time and zone
class BankTransaction {
    private String transactionId;
    private String customerId;
    private double amount;
    private ZonedDateTime localDateTime;
    private Instant instant;

    // Constructor converts local date-time to an Instant for global comparison
    public BankTransaction(String transactionId, String customerId, double amount,
                           ZonedDateTime localDateTime) {
        this.transactionId = transactionId;
        this.customerId = customerId;
        this.amount = amount;
        this.localDateTime = localDateTime;
        this.instant = localDateTime.toInstant();
    }

    public String getTransactionId() { return transactionId; }
    public String getCustomerId() { return customerId; }
    public double getAmount() { return amount; }
    public ZonedDateTime getLocalDateTime() { return localDateTime; }
    public Instant getInstant() { return instant; }

    @Override
    public String toString() {
        return transactionId + " | " + customerId + " | " + amount + " | " + localDateTime;
    }
}

public class BankingAudit {

    // Formatters for parsing input and displaying output
    private static final DateTimeFormatter INPUT_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    private static final DateTimeFormatter UTC_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");
    private static final DateTimeFormatter DISPLAY_FORMATTER = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");

    // Business constraints
    private static final int MAX_TRANSACTIONS = 100;
    private static final long CLOSE_THRESHOLD_MINUTES = 5;

    private List<BankTransaction> transactions;
    private ZoneId displayZone;

    // Constructor accepts the user-selected display time zone
    public BankingAudit(ZoneId displayZone) {
        this.transactions = new ArrayList<>();
        this.displayZone = displayZone;
    }

    public List<BankTransaction> getTransactions() { return transactions; }
    public ZoneId getDisplayZone() { return displayZone; }

    // Adds a transaction after validating uniqueness, amount, and capacity
    public boolean addTransaction(BankTransaction transaction) {
        for (BankTransaction existing : transactions) {
            if (existing.getTransactionId().equals(transaction.getTransactionId())) {
                System.out.println("Error: Duplicate transaction ID " + transaction.getTransactionId());
                return false;
            }
        }
        if (transaction.getAmount() <= 0) {
            System.out.println("Error: Transaction amount must be greater than zero.");
            return false;
        }
        if (transactions.size() >= MAX_TRANSACTIONS) {
            System.out.println("Error: Maximum 100 transactions allowed.");
            return false;
        }
        transactions.add(transaction);
        return true;
    }

    // Sorts transactions chronologically by Instant
    public void sortTransactions() {
        Collections.sort(transactions, Comparator.comparing(BankTransaction::getInstant));
    }

    // Displays all transactions in UTC timeline order
    public void displayUtcTimeline() {
        System.out.println("Chronological UTC timeline:");
        for (BankTransaction txn : transactions) {
            System.out.println(txn.getTransactionId() + "  " + txn.getInstant().atZone(ZoneId.of("UTC")).toLocalTime().format(UTC_FORMATTER) + " UTC");
        }
    }

    // Identifies every pair of transactions separated by 5 minutes or less
    public void displayClosePairs() {
        System.out.println();
        System.out.println("Close transaction pairs (<= 5 minutes):");
        boolean found = false;
        for (int i = 0; i < transactions.size(); i++) {
            for (int j = i + 1; j < transactions.size(); j++) {
                long diffMinutes = Duration.between(transactions.get(i).getInstant(), transactions.get(j).getInstant()).abs().toMinutes();
                if (diffMinutes <= CLOSE_THRESHOLD_MINUTES) {
                    System.out.println(transactions.get(i).getTransactionId() + " & " + transactions.get(j).getTransactionId()
                        + " : " + diffMinutes + " minutes");
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("None");
        }
    }

    // Identifies pairs that occurred at exactly the same instant
    public void displaySameInstantPairs() {
        System.out.println();
        System.out.println("Same instant:");
        boolean found = false;
        for (int i = 0; i < transactions.size(); i++) {
            for (int j = i + 1; j < transactions.size(); j++) {
                if (transactions.get(i).getInstant().equals(transactions.get(j).getInstant())) {
                    System.out.println(transactions.get(i).getTransactionId() + " & " + transactions.get(j).getTransactionId());
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("None");
        }
    }

    // Converts all transactions into the user-selected display zone
    public void displayZoneConversion() {
        System.out.println();
        System.out.println("Display-zone conversion:");
        for (BankTransaction txn : transactions) {
            ZonedDateTime zoned = txn.getInstant().atZone(displayZone);
            System.out.println(txn.getTransactionId() + " : " + zoned.format(DISPLAY_FORMATTER));
        }
    }

    // Generates the complete chronological audit report
    public void generateReport() {
        System.out.println("========== BANK AUDIT REPORT ==========");
        System.out.println();
        sortTransactions();
        displayUtcTimeline();
        displayClosePairs();
        displaySameInstantPairs();
        displayZoneConversion();
        System.out.println();
        System.out.println("=======================================");
    }

    // Main method: takes user input for transactions and generates audit report
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Display Zone (e.g., America/New_York): ");
        String displayZoneInput = scanner.nextLine().trim();
        ZoneId displayZone = null;
        try {
            displayZone = ZoneId.of(displayZoneInput);
        } catch (Exception e) {
            System.out.println("Invalid time zone ID. Using UTC as default.");
            displayZone = ZoneId.of("UTC");
        }

        BankingAudit audit = new BankingAudit(displayZone);

        System.out.print("Number of Transactions: ");
        int numTransactions = 0;
        try {
            numTransactions = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            numTransactions = 0;
        }

        // Read each transaction: TXNID | CUSTID | AMOUNT | yyyy-MM-dd'T'HH:mm:ss | ZoneId
        for (int i = 0; i < numTransactions; i++) {
            System.out.println("Transaction " + (i + 1) + " (format: TXNID | CUSTID | AMOUNT | yyyy-MM-dd'T'HH:mm:ss | ZoneId):");
            String line = scanner.nextLine().trim();
            String[] parts = line.split("\\|");
            if (parts.length != 5) {
                System.out.println("Invalid format. Skipping transaction.");
                continue;
            }
            String txnId = parts[0].trim();
            String custId = parts[1].trim();
            double amount;
            try {
                amount = Double.parseDouble(parts[2].trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Skipping transaction.");
                continue;
            }
            ZonedDateTime localDateTime = null;
            try {
                localDateTime = ZonedDateTime.parse(parts[3].trim() + "|" + parts[4].trim(),
                    DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss|zzzz"));
            } catch (Exception e) {
                try {
                    ZoneId zone = ZoneId.of(parts[4].trim());
                    localDateTime = LocalDateTime.parse(parts[3].trim(), INPUT_FORMATTER).atZone(zone);
                } catch (Exception ex) {
                    System.out.println("Invalid date-time or time zone. Skipping transaction.");
                    continue;
                }
            }

            BankTransaction txn = new BankTransaction(txnId, custId, amount, localDateTime);
            audit.addTransaction(txn);
        }

        scanner.close();

        audit.generateReport();
    }
}
