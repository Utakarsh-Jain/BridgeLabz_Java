
/*
 * Insurance Policy Management System
 * Store unique policies using HashSet, LinkedHashSet, and TreeSet.
 * Input is taken from the user.
 *
 * Concepts: HashSet, LinkedHashSet, TreeSet, LocalDate, Scanner, Comparable
 */

package main.java.Collections.SetInterface;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.Scanner;

class InsurancePolicy implements Comparable<InsurancePolicy> {
    int policyNumber;
    String policyholderName;
    LocalDate expiryDate;
    String coverageType;
    double premiumAmount;

    public InsurancePolicy(int policyNumber, String policyholderName, LocalDate expiryDate, String coverageType, double premiumAmount) {
        this.policyNumber = policyNumber;
        this.policyholderName = policyholderName;
        this.expiryDate = expiryDate;
        this.coverageType = coverageType;
        this.premiumAmount = premiumAmount;
    }

    // equals: Two policies are equal if they have the same policy number
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof InsurancePolicy)) return false;
        InsurancePolicy other = (InsurancePolicy) obj;
        return policyNumber == other.policyNumber;
    }

    // hashCode: Based on policy number for consistent hashing
    @Override
    public int hashCode() {
        return Objects.hash(policyNumber);
    }

    // compareTo: Compare by expiry date, then by policy number for tie-breaking
    @Override
    public int compareTo(InsurancePolicy other) {
        int result = expiryDate.compareTo(other.expiryDate);
        if (result == 0) {
            return Integer.compare(policyNumber, other.policyNumber);
        }
        return result;
    }

    @Override
    public String toString() {
        return "Policy Number: " + policyNumber + ", Name: " + policyholderName + ", Expiry: " + expiryDate + ", Coverage: " + coverageType + ", Premium: " + premiumAmount;
    }
}

public class InsurancePolicyManagement {
    static HashSet<InsurancePolicy> hashSet = new HashSet<>();         // Fast lookups, no order
    static LinkedHashSet<InsurancePolicy> linkedHashSet = new LinkedHashSet<>(); // Maintains insertion order
    static TreeSet<InsurancePolicy> treeSet = new TreeSet<>();         // Sorted by expiry date

    // Add a policy to all three sets (only if not duplicate)
    static void addPolicy(InsurancePolicy policy) {
        if (hashSet.add(policy)) { // add returns false if duplicate
            linkedHashSet.add(policy);
            treeSet.add(policy);
            System.out.println("Policy added successfully.");
        } else {
            System.out.println("Duplicate policy number: " + policy.policyNumber);
        }
    }

    // Display all unique policies from HashSet
    static void displayPolicies() {
        System.out.println("\nAll Unique Policies:");
        for (InsurancePolicy policy : hashSet) {
            System.out.println(policy);
        }
    }

    // Display policies expiring within next 30 days using TreeSet (sorted by expiry)
    static void expiringSoon() {
        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(30);
        System.out.println("\nPolicies Expiring Within 30 Days:");
        for (InsurancePolicy policy : treeSet) {
            if (!policy.expiryDate.isBefore(today) && !policy.expiryDate.isAfter(limit)) {
                System.out.println(policy);
            }
        }
    }

    // Search and display policies by coverage type
    static void searchByCoverage(String coverage) {
        System.out.println("\nPolicies with Coverage: " + coverage);
        for (InsurancePolicy policy : hashSet) {
            if (policy.coverageType.equalsIgnoreCase(coverage)) {
                System.out.println(policy);
            }
        }
    }

    // Check if a policy number already exists in the set
    static void detectDuplicate(InsurancePolicy policy) {
        if (hashSet.contains(policy)) {
            System.out.println("\nDuplicate policy number found: " + policy.policyNumber);
        } else {
            System.out.println("\nNo duplicate found for policy number: " + policy.policyNumber);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        System.out.print("Enter number of policies to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("Enter policy number: ");
            int policyNumber = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            System.out.print("Enter policyholder name: ");
            String policyholderName = scanner.nextLine();
            System.out.print("Enter expiry date (yyyy-MM-dd): ");
            LocalDate expiryDate = LocalDate.parse(scanner.nextLine(), formatter);
            System.out.print("Enter coverage type: ");
            String coverageType = scanner.nextLine();
            System.out.print("Enter premium amount: ");
            double premiumAmount = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            addPolicy(new InsurancePolicy(policyNumber, policyholderName, expiryDate, coverageType, premiumAmount));
        }

        displayPolicies();

        System.out.println("\nPolicies in Insertion Order:");
        for (InsurancePolicy policy : linkedHashSet) {
            System.out.println(policy);
        }

        System.out.println("\nPolicies Sorted by Expiry Date:");
        for (InsurancePolicy policy : treeSet) {
            System.out.println(policy);
        }

        expiringSoon();

        System.out.print("\nEnter coverage type to search: ");
        String coverage = scanner.nextLine();
        searchByCoverage(coverage);

        System.out.print("\nEnter policy number to check for duplicate: ");
        int dupNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        detectDuplicate(new InsurancePolicy(dupNumber, "Test", LocalDate.now(), "Auto", 1000));

        scanner.close(); // Release scanner resources
    }
}
