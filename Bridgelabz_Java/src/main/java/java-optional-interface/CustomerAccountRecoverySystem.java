
/*
 * Problem 1: Customer Account Recovery System
 * Industry: Banking
 * Difficulty: Easy
 * Functional concepts: Optional, ofNullable(), orElse(), orElseGet(), ifPresent()
 * Scenario: A banking application lets customers retrieve account information using a registered mobile number.
 * Some customers may not have an active account associated with the supplied number.
 * Handle missing account information without NullPointerException.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java_optional_interface;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

// Data model: Account ID; Customer Name; Mobile Number; Account Type; Account Balance; Account Status
class Account {
    private final String accountId;
    private final String customerName;
    private final String mobileNumber;
    private final String accountType;
    private final double accountBalance;
    private final String accountStatus; // ACTIVE or INACTIVE

    public Account(String accountId, String customerName, String mobileNumber,
                   String accountType, double accountBalance, String accountStatus) {
        this.accountId = accountId;
        this.customerName = customerName;
        this.mobileNumber = mobileNumber;
        this.accountType = accountType;
        this.accountBalance = accountBalance;
        this.accountStatus = accountStatus;
    }

    public String getAccountId() { return accountId; }
    public String getCustomerName() { return customerName; }
    public String getMobileNumber() { return mobileNumber; }
    public String getAccountType() { return accountType; }
    public double getAccountBalance() { return accountBalance; }
    public String getAccountStatus() { return accountStatus; }

    @Override
    public String toString() {
        return "Account ID: " + accountId + ", Customer: " + customerName +
               ", Balance: " + accountBalance + ", Status: " + accountStatus;
    }
}

// Repository to find account by mobile number using Optional
class AccountRepository {
    private final List<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {
        accounts.add(account);
    }

    // Returns Optional<Account> - never returns null
    public Optional<Account> findByMobileNumber(String mobileNumber) {
        return accounts.stream()
                .filter(acc -> acc.getMobileNumber().equals(mobileNumber))
                .findFirst(); // Returns Optional.empty() if not found
    }
}

public class CustomerAccountRecoverySystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AccountRepository repo = new AccountRepository();

        // Pre-populate sample accounts (in a real system, this would come from a database)
        repo.addAccount(new Account("A101", "Rahul", "9876543210", "SAVINGS", 50000, "ACTIVE"));
        repo.addAccount(new Account("A102", "Priya", "9876543211", "CURRENT", 75000, "INACTIVE"));
        repo.addAccount(new Account("A103", "Arjun", "9876543212", "SAVINGS", 25000, "ACTIVE"));

        System.out.println("========== ACCOUNT SEARCH ==========\n");

        System.out.print("Enter number of searches: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter mobile number to search: ");
            String mobileNumber = scanner.nextLine();

            // Validate mobile number: exactly 10 digits
            if (!mobileNumber.matches("^[0-9]{10}$")) {
                System.out.println("Invalid mobile number. Must be exactly 10 digits.");
                continue;
            }

            // Use Optional.ofNullable equivalent via Optional from stream
            Optional<Account> optionalAccount = repo.findByMobileNumber(mobileNumber);

            System.out.println("\nMobile: " + mobileNumber);

            // Use filter() to check if account is ACTIVE
            Optional<Account> activeAccount = optionalAccount
                    .filter(acc -> acc.getAccountStatus().equalsIgnoreCase("ACTIVE"));

            if (activeAccount.isPresent()) {
                // Account found and active
                Account acc = activeAccount.get();
                System.out.println("Account Found: YES");
                System.out.println("Customer: " + acc.getCustomerName());
                System.out.println("Account ID: " + acc.getAccountId());
                System.out.println("Balance: " + acc.getAccountBalance());
                System.out.println("Status: ACTIVE");
                System.out.println("Message: Account is active and available for transactions.");
            } else if (optionalAccount.isPresent()) {
                // Account exists but is INACTIVE
                Account acc = optionalAccount.get();
                System.out.println("Account Found: YES");
                System.out.println("Customer: " + acc.getCustomerName());
                System.out.println("Status: INACTIVE");
                System.out.println("Message: Account is not available for transactions.");
            } else {
                // No account found - use orElseGet() for lazy fallback
                System.out.println("Account Found: NO");
                System.out.println("Message: Account not found.");

                // orElseGet(): lazy fallback - only executes when Optional is empty
                Account guestAccount = optionalAccount.orElseGet(() -> {
                    System.out.println("Creating temporary guest account...");
                    return new Account("GUEST", "Guest", mobileNumber, "GUEST", 0, "ACTIVE");
                });

                System.out.println("Guest Response: Temporary guest session created for " +
                        guestAccount.getCustomerName());
            }

            System.out.println();
        }

        System.out.println("========================================");
        scanner.close();
    }
}
