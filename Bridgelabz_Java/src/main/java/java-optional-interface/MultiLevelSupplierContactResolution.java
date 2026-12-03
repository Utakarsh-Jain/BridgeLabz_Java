
/*
 * Problem 8: Multi-Level Supplier Contact Resolution
 * Industry: Supply Chain
 * Difficulty: Medium
 * Functional concepts: Optional, flatMap(), map(), filter(), orElseGet(), Stream API
 * Scenario: A manufacturing company purchases raw materials from suppliers. Each supplier may
 * have multiple registered contacts, but not every contact is active. Identify the best available
 * contact for urgent procurement.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java_optional_interface;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

// Contact class
class Contact {
    private final String contactId;
    private final String name;
    private final String phone;
    private final String email;
    private final String availability; // AVAILABLE or UNAVAILABLE
    private final int priority; // 1 = primary, 2 = secondary

    public Contact(String contactId, String name, String phone, String email,
                   String availability, int priority) {
        this.contactId = contactId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.availability = availability;
        this.priority = priority;
    }

    public String getContactId() { return contactId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public String getAvailability() { return availability; }
    public int getPriority() { return priority; }
}

// Supplier class
class Supplier {
    private final String supplierId;
    private final String name;
    private final String materialCategory;
    private final String status; // ACTIVE or INACTIVE
    private final Optional<Contact> primaryContact; // Optional
    private final Optional<Contact> secondaryContact; // Optional
    private final double rating;

    public Supplier(String supplierId, String name, String materialCategory, String status,
                    Optional<Contact> primaryContact, Optional<Contact> secondaryContact, double rating) {
        this.supplierId = supplierId;
        this.name = name;
        this.materialCategory = materialCategory;
        this.status = status;
        this.primaryContact = primaryContact;
        this.secondaryContact = secondaryContact;
        this.rating = rating;
    }

    public String getSupplierId() { return supplierId; }
    public String getName() { return name; }
    public String getMaterialCategory() { return materialCategory; }
    public String getStatus() { return status; }
    public Optional<Contact> getPrimaryContact() { return primaryContact; }
    public Optional<Contact> getSecondaryContact() { return secondaryContact; }
    public double getRating() { return rating; }
}

// Repository to find supplier by ID using Optional
class SupplierRepository {
    private final List<Supplier> suppliers = new ArrayList<>();

    public void addSupplier(Supplier supplier) {
        suppliers.add(supplier);
    }

    public Optional<Supplier> findById(String supplierId) {
        return suppliers.stream()
                .filter(s -> s.getSupplierId().equals(supplierId))
                .findFirst();
    }

    public List<Supplier> getAllSuppliers() {
        return new ArrayList<>(suppliers);
    }
}

public class MultiLevelSupplierContactResolution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SupplierRepository repo = new SupplierRepository();

        // Pre-populate sample suppliers
        repo.addSupplier(new Supplier("S101", "ABC Metals", "STEEL", "ACTIVE",
                Optional.of(new Contact("C1", "Rahul", "9876543210", "rahul@abc.com", "AVAILABLE", 1)),
                Optional.of(new Contact("C2", "Priya", "9876543211", "priya@abc.com", "AVAILABLE", 2)),
                4.5));
        repo.addSupplier(new Supplier("S102", "Global Steel", "STEEL", "ACTIVE",
                Optional.of(new Contact("C3", "Arjun", "9876543212", "arjun@gs.com", "UNAVAILABLE", 1)),
                Optional.of(new Contact("C4", "Sneha", "9876543213", "sneha@gs.com", "AVAILABLE", 2)),
                4.8));
        repo.addSupplier(new Supplier("S103", "Metro Metals", "STEEL", "INACTIVE",
                Optional.of(new Contact("C5", "Kiran", "9876543214", "kiran@mm.com", "AVAILABLE", 1)),
                Optional.empty(), 4.9));
        repo.addSupplier(new Supplier("S104", "Prime Materials", "STEEL", "ACTIVE",
                Optional.empty(), Optional.empty(), 4.2));

        System.out.println("========== SUPPLIER CONTACT RESOLUTION ==========\n");

        System.out.print("Enter number of suppliers to check: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter supplier ID: ");
            String supplierId = scanner.nextLine();

            // Use Optional<Supplier> from repository
            Optional<Supplier> optionalSupplier = repo.findById(supplierId);

            if (optionalSupplier.isEmpty()) {
                System.out.println("\nSupplier: " + supplierId);
                System.out.println("Status: SUPPLIER NOT FOUND");
                System.out.println();
                continue;
            }

            Supplier supplier = optionalSupplier.get();

            System.out.println("\nSupplier: " + supplier.getName());

            // Filter: inactive suppliers must not be considered
            if (!supplier.getStatus().equalsIgnoreCase("ACTIVE")) {
                System.out.println("Status: SUPPLIER INACTIVE");
                System.out.println();
                continue;
            }

            // Use flatMap() to retrieve primary contact if available and active
            Optional<Contact> selectedContact = optionalSupplier
                    .flatMap(Supplier::getPrimaryContact) // Optional<Contact>
                    .filter(c -> c.getAvailability().equalsIgnoreCase("AVAILABLE")) // Filter: active only
                    .map(c -> {
                        System.out.println("Selected Contact: " + c.getName());
                        System.out.println("Contact Type: PRIMARY");
                        System.out.println("Phone: " + c.getPhone());
                        return c;
                    });

            // If primary contact is unavailable, fall back to secondary contact
            if (!selectedContact.isPresent()) {
                selectedContact = optionalSupplier
                        .flatMap(Supplier::getSecondaryContact)
                        .filter(c -> c.getAvailability().equalsIgnoreCase("AVAILABLE"))
                        .map(c -> {
                            System.out.println("Selected Contact: " + c.getName());
                            System.out.println("Contact Type: SECONDARY");
                            System.out.println("Phone: " + c.getPhone());
                            return c;
                        });
            }

            if (!selectedContact.isPresent()) {
                System.out.println("Status: NO AVAILABLE CONTACT");
            }

            System.out.println();
        }

        System.out.println();

        // Extended: Search suppliers for a material category and select the highest-rated
        // supplier with an available contact
        System.out.print("Enter material category to find best supplier: ");
        String category = scanner.nextLine();

        System.out.println("\n========== BEST SUPPLIER ==========\n");

        // Use Stream API to find the best supplier
        Optional<Supplier> bestSupplier = repo.getAllSuppliers().stream()
                // Filter: inactive suppliers must not be considered
                .filter(s -> s.getStatus().equalsIgnoreCase("ACTIVE"))
                // Filter: must have at least one available contact
                .filter(s -> s.getPrimaryContact()
                        .filter(c -> c.getAvailability().equalsIgnoreCase("AVAILABLE"))
                        .isPresent()
                        || s.getSecondaryContact()
                        .filter(c -> c.getAvailability().equalsIgnoreCase("AVAILABLE"))
                        .isPresent())
                // Select highest-rated supplier
                .max(Comparator.comparingDouble(Supplier::getRating));

        if (bestSupplier.isPresent()) {
            Supplier supplier = bestSupplier.get();
            System.out.println("Supplier: " + supplier.getName());
            System.out.println("Rating: " + supplier.getRating());

            // Find the best contact for this supplier
            Optional<Contact> bestContact = supplier.getPrimaryContact()
                    .filter(c -> c.getAvailability().equalsIgnoreCase("AVAILABLE"))
                    .map(c -> {
                        System.out.println("Selected Contact: " + c.getName());
                        System.out.println("Contact Type: PRIMARY");
                        System.out.println("Phone: " + c.getPhone());
                        return c;
                    })
                    .or(() -> supplier.getSecondaryContact()
                            .filter(c -> c.getAvailability().equalsIgnoreCase("AVAILABLE"))
                            .map(c -> {
                                System.out.println("Selected Contact: " + c.getName());
                                System.out.println("Contact Type: SECONDARY");
                                System.out.println("Phone: " + c.getPhone());
                                return c;
                            }));

            if (!bestContact.isPresent()) {
                System.out.println("Selected Contact: NONE");
            }
        } else {
            System.out.println("No suitable supplier found for category: " + category);
        }

        System.out.println();
        scanner.close();
    }
}
