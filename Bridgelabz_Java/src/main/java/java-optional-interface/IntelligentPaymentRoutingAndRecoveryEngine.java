
/*
 * Problem 9: Intelligent Payment Routing and Recovery Engine
 * Industry: FinTech
 * Difficulty: Hard
 * Functional concepts: Optional, flatMap(), map(), filter(), orElseGet(), orElseThrow(),
 *                      OptionalDouble, Stream API, Functional Composition
 * Scenario: A FinTech payment gateway processes transactions through multiple providers.
 * The preferred provider may be unavailable, the customer may have insufficient balance,
 * or an instrument may be expired. Resolve a valid instrument, select a provider,
 * and process payment with fallback.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java_optional_interface;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Scanner;

// Instrument class
class Instrument {
    private final String id;
    private final String type;
    private final double balance;
    private final LocalDate expiryDate;
    private final boolean verified;

    public Instrument(String id, String type, double balance, LocalDate expiryDate, boolean verified) {
        this.id = id;
        this.type = type;
        this.balance = balance;
        this.expiryDate = expiryDate;
        this.verified = verified;
    }

    public String getId() { return id; }
    public String getType() { return type; }
    public double getBalance() { return balance; }
    public LocalDate getExpiryDate() { return expiryDate; }
    public boolean isVerified() { return verified; }
}

// Wallet class
class Wallet {
    private final String id;
    private final double balance;

    public Wallet(String id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public String getId() { return id; }
    public double getBalance() { return balance; }
}

// Customer class
class Customer {
    private final String customerId;
    private final String name;
    private final Optional<Instrument> primaryInstrument;
    private final Optional<Instrument> secondaryInstrument;
    private final Optional<Wallet> wallet;

    public Customer(String customerId, String name,
                    Optional<Instrument> primaryInstrument,
                    Optional<Instrument> secondaryInstrument,
                    Optional<Wallet> wallet) {
        this.customerId = customerId;
        this.name = name;
        this.primaryInstrument = primaryInstrument;
        this.secondaryInstrument = secondaryInstrument;
        this.wallet = wallet;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public Optional<Instrument> getPrimaryInstrument() { return primaryInstrument; }
    public Optional<Instrument> getSecondaryInstrument() { return secondaryInstrument; }
    public Optional<Wallet> getWallet() { return wallet; }
}

// PaymentInstrumentResolver - resolves payment instrument with fallback
class PaymentInstrumentResolver {
    public Optional<Instrument> resolveInstrument(Customer customer, double amount) {
        // Stage 1: Try primary instrument
        Optional<Instrument> primary = customer.getPrimaryInstrument()
                .filter(inst -> inst.isVerified())
                .filter(inst -> !inst.getExpiryDate().isBefore(LocalDate.now()))
                .filter(inst -> inst.getBalance() >= amount);

        if (primary.isPresent()) {
            System.out.println("Primary Instrument: " + primary.get().getId() + " - VALID");
            return primary;
        }

        System.out.println("Primary Instrument: " +
                customer.getPrimaryInstrument().map(Instrument::getId).orElse("None") +
                " - " + getRejectionReason(customer.getPrimaryInstrument(), amount));

        // Stage 2: Try secondary instrument
        Optional<Instrument> secondary = customer.getSecondaryInstrument()
                .filter(inst -> inst.isVerified())
                .filter(inst -> !inst.getExpiryDate().isBefore(LocalDate.now()))
                .filter(inst -> inst.getBalance() >= amount);

        if (secondary.isPresent()) {
            System.out.println("Fallback Instrument: " + secondary.get().getId() + " - VALID");
            return secondary;
        }

        System.out.println("Fallback Instrument: " +
                customer.getSecondaryInstrument().map(Instrument::getId).orElse("None") +
                " - " + getRejectionReason(customer.getSecondaryInstrument(), amount));

        // Stage 3: Try wallet
        Optional<Instrument> walletAsInstrument = customer.getWallet()
                .filter(w -> w.getBalance() >= amount)
                .map(w -> new Instrument(w.getId(), "WALLET", w.getBalance(),
                        LocalDate.now().plusYears(10), true));

        if (walletAsInstrument.isPresent()) {
            System.out.println("Fallback Instrument: " + walletAsInstrument.get().getId() + " - VALID");
            return walletAsInstrument;
        }

        System.out.println("Fallback Instrument: Wallet - " +
                (customer.getWallet().map(w -> w.getBalance() < amount).orElse(true) ?
                        "Insufficient balance" : "Not available"));

        return Optional.empty(); // No valid instrument
    }

    private String getRejectionReason(Optional<Instrument> inst, double amount) {
        if (!inst.isPresent()) return "Not available";
        Instrument i = inst.get();
        if (!i.isVerified()) return "Unverified";
        if (i.getExpiryDate().isBefore(LocalDate.now())) return "Expired";
        if (i.getBalance() < amount) return "Insufficient balance";
        return "Invalid";
    }
}

// PaymentProvider class
class PaymentProvider {
    private final String id;
    private final String name;
    private final String status;
    private final double transactionLimit;
    private final double successRate;

    public PaymentProvider(String id, String name, String status,
                           double transactionLimit, double successRate) {
        this.id = id;
        this.name = name;
        this.status = status;
        this.transactionLimit = transactionLimit;
        this.successRate = successRate;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getStatus() { return status; }
    public double getTransactionLimit() { return transactionLimit; }
    public double getSuccessRate() { return successRate; }
}

// PaymentReceipt class
class PaymentReceipt {
    private final String transactionId;
    private final String status;
    private final String providerName;
    private final double amount;

    public PaymentReceipt(String transactionId, String status, String providerName, double amount) {
        this.transactionId = transactionId;
        this.status = status;
        this.providerName = providerName;
        this.amount = amount;
    }

    public String getTransactionId() { return transactionId; }
    public String getStatus() { return status; }
    public String getProviderName() { return providerName; }
    public double getAmount() { return amount; }
}

public class IntelligentPaymentRoutingAndRecoveryEngine {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pre-populate customers
        List<Customer> customers = new ArrayList<>();
        customers.add(new Customer("C101", "Rahul",
                Optional.of(new Instrument("Card101", "CREDIT", 10000,
                        LocalDate.of(2025, 1, 1), true)), // Expired
                Optional.of(new Instrument("Card102", "DEBIT", 50000,
                        LocalDate.of(2028, 1, 1), true)), // Valid
                Optional.of(new Wallet("Wallet101", 10000))));
        customers.add(new Customer("C102", "Priya",
                Optional.of(new Instrument("Card201", "CREDIT", 2000,
                        LocalDate.of(2028, 1, 1), true)), // Valid but low balance
                Optional.empty(),
                Optional.of(new Wallet("Wallet201", 10000))));
        customers.add(new Customer("C103", "Arjun",
                Optional.empty(), Optional.empty(), Optional.empty())); // No instruments

        // Pre-populate providers
        List<PaymentProvider> providers = new ArrayList<>();
        providers.add(new PaymentProvider("PG101", "PayFast", "ACTIVE", 20000, 95.0));
        providers.add(new PaymentProvider("PG102", "SecurePay", "ACTIVE", 10000, 98.0));
        providers.add(new PaymentProvider("PG103", "QuickMoney", "INACTIVE", 50000, 99.0));

        System.out.println("========== PAYMENT ROUTING REPORT ==========\n");

        System.out.print("Enter number of transactions: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        PaymentInstrumentResolver resolver = new PaymentInstrumentResolver();

        int totalTransactions = 0;
        int successful = 0;
        int failed = 0;
        int fallbackUsage = 0;
        BigDecimal totalValue = BigDecimal.ZERO;

        for (int i = 0; i < n; i++) {
            System.out.println("\nTransaction " + (i + 1) + ":");
            System.out.print("Enter transaction ID: ");
            String txnId = scanner.nextLine();
            System.out.print("Enter customer ID: ");
            String customerId = scanner.nextLine();
            System.out.print("Enter amount: ");
            double amount = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            // Find customer
            Optional<Customer> optionalCustomer = customers.stream()
                    .filter(c -> c.getCustomerId().equals(customerId))
                    .findFirst();

            if (optionalCustomer.isEmpty()) {
                System.out.println("\nTransaction: " + txnId);
                System.out.println("Customer: " + customerId);
                System.out.println("Payment Status: FAILED");
                System.out.println("Reason: Customer not found");
                totalTransactions++;
                failed++;
                continue;
            }

            Customer customer = optionalCustomer.get();

            // Resolve instrument
            Optional<Instrument> instrument = resolver.resolveInstrument(customer, amount);

            if (instrument.isEmpty()) {
                System.out.println("\nTransaction: " + txnId);
                System.out.println("Customer: " + customer.getName());
                System.out.println("Payment Status: FAILED");
                System.out.println("Reason: No valid payment instrument found");
                totalTransactions++;
                failed++;
                continue;
            }

            // Select provider - filter by instrument compatibility, ACTIVE status, transaction limit
            Optional<PaymentProvider> bestProvider = providers.stream()
                    .filter(p -> p.getStatus().equalsIgnoreCase("ACTIVE"))
                    .filter(p -> p.getTransactionLimit() >= amount)
                    .max(Comparator.comparingDouble(PaymentProvider::getSuccessRate));

            if (bestProvider.isEmpty()) {
                System.out.println("\nTransaction: " + txnId);
                System.out.println("Customer: " + customer.getName());
                System.out.println("Payment Status: FAILED");
                System.out.println("Reason: No available provider");
                totalTransactions++;
                failed++;
                continue;
            }

            PaymentProvider provider = bestProvider.get();

            // Process payment
            System.out.println("\nTransaction: " + txnId);
            System.out.println("Customer: " + customer.getName());
            System.out.println("Primary Instrument: " +
                    customer.getPrimaryInstrument().map(Instrument::getId).orElse("None"));
            System.out.println("Status: PROCESSING");
            System.out.println("Fallback Instrument: " + instrument.get().getId());
            System.out.println("Selected Provider: " + provider.getName());
            System.out.println("Payment Status: SUCCESS");
            System.out.println("Amount: " + (int) amount);
            System.out.println("Recovery: " +
                    (instrument.get().getId().equals(
                            customer.getPrimaryInstrument().map(Instrument::getId).orElse("")) ?
                            "PRIMARY INSTRUMENT USED" :
                            (customer.getSecondaryInstrument().map(Instrument::getId)
                                    .equals(instrument.get().getId()) ?
                                            "SECONDARY INSTRUMENT USED" : "WALLET USED")));

            totalTransactions++;
            successful++;
            totalValue = totalValue.add(BigDecimal.valueOf(amount));
            if (!instrument.get().getId().equals(
                    customer.getPrimaryInstrument().map(Instrument::getId).orElse(""))) {
                fallbackUsage++;
            }
        }

        // Summary using Stream API and Collectors
        System.out.println("\n========== SUMMARY ==========");
        System.out.println("Total Transactions: " + totalTransactions);
        System.out.println("Successful: " + successful);
        System.out.println("Failed: " + failed);
        System.out.println("Fallback Instrument Usage: " + fallbackUsage);

        System.out.println();
        scanner.close();
    }
}
