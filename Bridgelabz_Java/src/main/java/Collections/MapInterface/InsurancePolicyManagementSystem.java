
/*
 * Insurance Policy Management System
 * Store and manage insurance policies using HashMap, LinkedHashMap, and TreeMap.
 * Input is taken from the user.
 *
 * Concepts: HashMap, LinkedHashMap, TreeMap, LocalDate, Scanner
 */

package main.java.Collections.MapInterface;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.Scanner;

// Class representing an individual insurance policy
class InsurancePolicy {

    // Data members to store insurance policy details
    private String policyNumber;
    private String policyholderName;
    private LocalDate expiryDate;

    // Constructor to initialize insurance policy details
    public InsurancePolicy(String policyNumber, String policyholderName, LocalDate expiryDate) {
        this.policyNumber = policyNumber;
        this.policyholderName = policyholderName;
        this.expiryDate = expiryDate;
    }

    // Getter method to return policy number
    public String getPolicyNumber() {
        return policyNumber;
    }

    // Getter method to return policyholder name
    public String getPolicyholderName() {
        return policyholderName;
    }

    // Getter method to return policy expiry date
    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    // Override toString() to display policy details in readable format
    @Override
    public String toString() {
        return "Policy Number: " + policyNumber + ", Policyholder: " + policyholderName + ", Expiry Date: " + expiryDate;
    }
}

public class InsurancePolicyManagementSystem {

    // HashMap stores policies using policy number as the key
    private HashMap<String, InsurancePolicy> policies = new HashMap<>();

    // LinkedHashMap maintains the order in which policies are added
    private LinkedHashMap<String, InsurancePolicy> insertionOrder = new LinkedHashMap<>();

    // TreeMap stores policies sorted by their expiry dates
    // Multiple policies can have the same expiry date, so a List is used
    private TreeMap<LocalDate, List<InsurancePolicy>> expiryOrder = new TreeMap<>();

    // Method to add a new insurance policy
    public void addPolicy(InsurancePolicy policy) {

        // Get the policy number from the policy object
        String number = policy.getPolicyNumber();

        // Check whether the policy number already exists
        if (policies.containsKey(number)) {
            System.out.println("Policy number already exists: " + number);
            return;
        }

        // Store policy in HashMap
        policies.put(number, policy);

        // Store policy in LinkedHashMap to maintain insertion order
        insertionOrder.put(number, policy);

        // Store policy in TreeMap according to its expiry date
        // Create a new list if the expiry date does not already exist
        expiryOrder.computeIfAbsent(policy.getExpiryDate(), k -> new ArrayList<>()).add(policy);
    }

    // Method to retrieve an insurance policy using its policy number
    public InsurancePolicy getPolicy(String policyNumber) {

        // Return the policy if found, otherwise return null
        return policies.get(policyNumber);
    }

    // Display all policies in the order they were added
    public void displayPoliciesInInsertionOrder() {

        // Iterate through all policy objects in LinkedHashMap
        for (InsurancePolicy policy : insertionOrder.values()) {
            System.out.println(policy);
        }
    }

    // Display all policies sorted by their expiry dates
    public void displayPoliciesByExpiryDate() {

        // Iterate through TreeMap values in ascending order of expiry dates
        for (List<InsurancePolicy> list : expiryOrder.values()) {

            // Display all policies having the same expiry date
            for (InsurancePolicy policy : list) {
                System.out.println(policy);
            }
        }
    }

    // Method to find policies that will expire within the next 30 days
    public List<InsurancePolicy> getPoliciesExpiringSoon() {

        // Get the current date
        LocalDate today = LocalDate.now();

        // Calculate the date after 30 days
        LocalDate limit = today.plusDays(30);

        // Create a list to store policies expiring within 30 days
        List<InsurancePolicy> result = new ArrayList<>();

        // Iterate through all policies stored in HashMap
        for (InsurancePolicy policy : policies.values()) {

            // Get the expiry date of the current policy
            LocalDate expiry = policy.getExpiryDate();

            // Check whether expiry date falls between today and the next 30 days
            if (!expiry.isBefore(today) && !expiry.isAfter(limit)) {

                // Add matching policy to the result list
                result.add(policy);
            }
        }

        // Return the list of policies expiring soon
        return result;
    }

    // Method to find all policies belonging to a particular policyholder
    public List<InsurancePolicy> getPoliciesByHolder(String name) {

        // Create a list to store matching policies
        List<InsurancePolicy> result = new ArrayList<>();

        // Iterate through all stored policies
        for (InsurancePolicy policy : policies.values()) {

            // Compare policyholder names without considering uppercase or lowercase
            if (policy.getPolicyholderName().equalsIgnoreCase(name)) {

                // Add matching policy to the result list
                result.add(policy);
            }
        }

        // Return all policies belonging to the given policyholder
        return result;
    }

    // Method to remove all policies whose expiry dates have already passed
    public void removeExpiredPolicies() {

        // Get the current date
        LocalDate today = LocalDate.now();

        // Create an Iterator to safely remove entries while traversing HashMap
        Iterator<Map.Entry<String, InsurancePolicy>> iterator = policies.entrySet().iterator();

        // Iterate through all policies
        while (iterator.hasNext()) {

            // Get the current policy object
            InsurancePolicy policy = iterator.next().getValue();

            // Check whether the policy expiry date is before today's date
            if (policy.getExpiryDate().isBefore(today)) {

                // Remove expired policy from HashMap using Iterator
                iterator.remove();

                // Remove the same policy from LinkedHashMap
                insertionOrder.remove(policy.getPolicyNumber());

                // Get the list of policies having the same expiry date
                List<InsurancePolicy> list = expiryOrder.get(policy.getExpiryDate());

                // Remove the expired policy from that list
                list.remove(policy);

                // If no policies remain for that expiry date, remove the TreeMap entry
                if (list.isEmpty()) {
                    expiryOrder.remove(policy.getExpiryDate());
                }
            }
        }
    }

    public static void main(String[] args) {

        // Create Scanner object to take input from the user
        Scanner scanner = new Scanner(System.in);

        // Define the date format expected from the user
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // Create InsurancePolicyManagementSystem object
        InsurancePolicyManagementSystem system = new InsurancePolicyManagementSystem();

        // Ask the user to enter the total number of insurance policies
        System.out.print("Enter number of policies: ");
        int n = scanner.nextInt();

        // Consume the leftover newline character
        scanner.nextLine();

        // Accept insurance policy details from the user
        for (int i = 0; i < n; i++) {

            // Read policy number
            System.out.print("Enter policy number: ");
            String policyNumber = scanner.nextLine();

            // Read policyholder name
            System.out.print("Enter policyholder name: ");
            String policyholderName = scanner.nextLine();

            // Read expiry date and convert String into LocalDate
            System.out.print("Enter expiry date (yyyy-MM-dd): ");
            LocalDate expiryDate = LocalDate.parse(scanner.nextLine(), formatter);

            // Create a new InsurancePolicy object and add it to the system
            system.addPolicy(new InsurancePolicy(policyNumber, policyholderName, expiryDate));
        }

        // Ask the user for a policy number to retrieve
        System.out.print("Enter policy number to retrieve: ");
        String searchNumber = scanner.nextLine();

        // Search and display the policy using its policy number
        System.out.println("Policy by Number: " + system.getPolicy(searchNumber));

        // Display policies in the order they were added
        System.out.println("\nPolicies in Insertion Order:");
        system.displayPoliciesInInsertionOrder();

        // Display policies sorted by expiry date
        System.out.println("\nPolicies Sorted by Expiry Date:");
        system.displayPoliciesByExpiryDate();

        // Find and display policies expiring within the next 30 days
        System.out.println("\nPolicies Expiring Within 30 Days:");
        for (InsurancePolicy policy : system.getPoliciesExpiringSoon()) {
            System.out.println(policy);
        }

        // Ask the user for a policyholder name to search
        System.out.print("\nEnter policyholder name to search: ");
        String holderName = scanner.nextLine();

        // Display all policies belonging to the entered policyholder
        System.out.println("Policies of " + holderName + ":");
        for (InsurancePolicy policy : system.getPoliciesByHolder(holderName)) {
            System.out.println(policy);
        }

        // Remove all policies whose expiry dates have passed
        system.removeExpiredPolicies();

        // Display remaining policies after removing expired policies
        System.out.println("\nPolicies After Removing Expired Policies:");
        system.displayPoliciesInInsertionOrder();

        // Close Scanner
        scanner.close();
    }
}
