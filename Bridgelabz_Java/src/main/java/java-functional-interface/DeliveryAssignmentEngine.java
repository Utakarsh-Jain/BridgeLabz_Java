
/*
Problem 4: Delivery Assignment and Route Prioritization
Industry: Logistics
Difficulty: Easy
Functional concepts: Comparator, Predicate, Function, Supplier
Scenario: A logistics company receives delivery requests from multiple locations.
All inputs are taken from the user.
*/

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

// Data model: Delivery ID; Destination; Distance in KM; Package Weight; Priority (EXPRESS / STANDARD); Delivery Charge
class Delivery {
    private final String deliveryId;
    private final String destination;
    private final double distanceKm;
    private final double packageWeightKg;
    private final String priority; // EXPRESS, STANDARD
    private final double baseDeliveryCharge;

    public Delivery(String deliveryId, String destination, double distanceKm,
                    double packageWeightKg, String priority, double baseDeliveryCharge) {
        this.deliveryId = deliveryId;
        this.destination = destination;
        this.distanceKm = distanceKm;
        this.packageWeightKg = packageWeightKg;
        this.priority = priority;
        this.baseDeliveryCharge = baseDeliveryCharge;
    }

    public String getDeliveryId() { return deliveryId; }
    public String getDestination() { return destination; }
    public double getDistanceKm() { return distanceKm; }
    public double getPackageWeightKg() { return packageWeightKg; }
    public String getPriority() { return priority; }
    public double getBaseDeliveryCharge() { return baseDeliveryCharge; }
}

public class DeliveryAssignmentEngine {

    // Predicate: Identify express deliveries
    public static final Predicate<Delivery> IS_EXPRESS =
        delivery -> "EXPRESS".equalsIgnoreCase(delivery.getPriority());

    // Predicate: Free-delivery eligibility: distance below 10 KM AND package weight below 5 KG
    public static final Predicate<Delivery> IS_FREE_DELIVERY_ELIGIBLE =
        delivery -> delivery.getDistanceKm() < 10 && delivery.getPackageWeightKg() < 5;

    // Function: Calculate final delivery charge:
    // EXPRESS costs 1.5 times the base charge; STANDARD costs base charge;
    // free-delivery eligibility overrides the charge
    public static final Function<Delivery, Double> DELIVERY_CHARGE_CALCULATOR =
        delivery -> {
            if (IS_FREE_DELIVERY_ELIGIBLE.test(delivery)) {
                return 0.0;
            }
            return "EXPRESS".equalsIgnoreCase(delivery.getPriority())
                ? delivery.getBaseDeliveryCharge() * 1.5
                : delivery.getBaseDeliveryCharge();
        };

    // Comparator: Sort deliveries: EXPRESS first; among equal priorities, shortest distance first
    public static final Comparator<Delivery> DELIVERY_COMPARATOR =
        (d1, d2) -> {
            boolean d1Express = IS_EXPRESS.test(d1);
            boolean d2Express = IS_EXPRESS.test(d2);
            if (d1Express && !d2Express) return -1;
            if (!d1Express && d2Express) return 1;
            return Double.compare(d1.getDistanceKm(), d2.getDistanceKm());
        };

    // Supplier: Generate a dispatch confirmation reference
    public static final Supplier<String> DISPATCH_REFERENCE_SUPPLIER = () -> {
        int ref = (int) (Math.random() * 9000) + 1000;
        return "DSP-" + ref;
    };

    // Validates delivery constraints
    public static boolean isValid(Delivery delivery) {
        if (delivery.getDeliveryId() == null || delivery.getDeliveryId().trim().isEmpty()) {
            System.out.println("Error: Delivery ID cannot be empty.");
            return false;
        }
        if (delivery.getDistanceKm() <= 0) {
            System.out.println("Error: Distance must be positive.");
            return false;
        }
        if (delivery.getPackageWeightKg() < 0) {
            System.out.println("Error: Package weight cannot be negative.");
            return false;
        }
        if (!"EXPRESS".equalsIgnoreCase(delivery.getPriority()) &&
            !"STANDARD".equalsIgnoreCase(delivery.getPriority())) {
            System.out.println("Error: Invalid priority. Must be EXPRESS or STANDARD.");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Delivery> deliveries = new ArrayList<>();

        System.out.print("Enter number of deliveries: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nDelivery " + (i + 1) + ":");
            System.out.print("Enter Delivery ID: ");
            String deliveryId = scanner.nextLine();
            System.out.print("Enter Destination: ");
            String destination = scanner.nextLine();
            System.out.print("Enter Distance in KM: ");
            double distanceKm = scanner.nextDouble();
            System.out.print("Enter Package Weight in KG: ");
            double packageWeightKg = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Enter Priority (EXPRESS/STANDARD): ");
            String priority = scanner.nextLine();
            System.out.print("Enter Base Delivery Charge: ");
            double baseDeliveryCharge = scanner.nextDouble();
            scanner.nextLine();

            deliveries.add(new Delivery(deliveryId, destination, distanceKm,
                packageWeightKg, priority, baseDeliveryCharge));
        }

        System.out.println("\n========== DELIVERY ASSIGNMENT AND ROUTE PRIORITIZATION ==========");
        System.out.println();

        // Validate and filter valid deliveries
        List<Delivery> validDeliveries = new ArrayList<>();
        for (Delivery delivery : deliveries) {
            if (isValid(delivery)) {
                validDeliveries.add(delivery);
            }
        }

        // Sort without modifying original list
        List<Delivery> sortedDeliveries = new ArrayList<>(validDeliveries);
        sortedDeliveries.sort(DELIVERY_COMPARATOR);

        for (Delivery delivery : sortedDeliveries) {
            double charge = DELIVERY_CHARGE_CALCULATOR.apply(delivery);
            String chargeStr = charge == 0 ? "FREE" : String.valueOf((int) charge);
            System.out.println(delivery.getDeliveryId() + " - " +
                               delivery.getPriority().toUpperCase() + " - " +
                               (int) delivery.getDistanceKm() + " KM - " + chargeStr);
        }

        System.out.println();
        System.out.println("Dispatch Reference: " + DISPATCH_REFERENCE_SUPPLIER.get());
        System.out.println();
        System.out.println("==================================================================");

        scanner.close();
    }
}
