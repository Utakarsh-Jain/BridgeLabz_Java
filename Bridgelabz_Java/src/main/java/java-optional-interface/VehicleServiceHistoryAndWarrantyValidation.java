
/*
 * Problem 7: Vehicle Service History and Warranty Validation
 * Industry: Automotive
 * Difficulty: Medium
 * Functional concepts: Optional, map(), flatMap(), filter(), orElseThrow(), OptionalLong
 * Scenario: An automobile manufacturer automates warranty validation. The system retrieves
 * warranty details and determines whether a repair is covered. Some vehicles may have incomplete
 * service histories or missing warranty information.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java_optional_interface;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.Scanner;

// Warranty class
class Warranty {
    private final int durationInYears;
    private final int maxCoveredKilometres;
    private final String type; // STANDARD or EXTENDED

    public Warranty(int durationInYears, int maxCoveredKilometres, String type) {
        this.durationInYears = durationInYears;
        this.maxCoveredKilometres = maxCoveredKilometres;
        this.type = type;
    }

    public int getDurationInYears() { return durationInYears; }
    public int getMaxCoveredKilometres() { return maxCoveredKilometres; }
    public String getType() { return type; }
}

// Vehicle class
class Vehicle {
    private final String vehicleId;
    private final String ownerName;
    private final LocalDate purchaseDate;
    private final OptionalLong currentOdometerReading; // Optional primitive
    private final Warranty warranty; // Can be null if no warranty

    public Vehicle(String vehicleId, String ownerName, LocalDate purchaseDate,
                   OptionalLong currentOdometerReading, Warranty warranty) {
        this.vehicleId = vehicleId;
        this.ownerName = ownerName;
        this.purchaseDate = purchaseDate;
        this.currentOdometerReading = currentOdometerReading;
        this.warranty = warranty;
    }

    public String getVehicleId() { return vehicleId; }
    public String getOwnerName() { return ownerName; }
    public LocalDate getPurchaseDate() { return purchaseDate; }
    public OptionalLong getCurrentOdometerReading() { return currentOdometerReading; }
    public Warranty getWarranty() { return warranty; }
}

// Repository to find vehicle by ID using Optional
class VehicleRepository {
    private final List<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public Optional<Vehicle> findByVehicleId(String vehicleId) {
        return vehicles.stream()
                .filter(v -> v.getVehicleId().equals(vehicleId))
                .findFirst();
    }
}

public class VehicleServiceHistoryAndWarrantyValidation {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        VehicleRepository repo = new VehicleRepository();

        // Pre-populate sample vehicles
        repo.addVehicle(new Vehicle("V101", "Rahul", LocalDate.of(2024, 1, 10),
                OptionalLong.of(15000), new Warranty(2, 50000, "STANDARD")));
        repo.addVehicle(new Vehicle("V102", "Priya", LocalDate.of(2021, 5, 20),
                OptionalLong.of(70000), new Warranty(3, 60000, "EXTENDED")));
        repo.addVehicle(new Vehicle("V103", "Arjun", LocalDate.of(2025, 3, 15),
                OptionalLong.of(8000), null)); // No warranty
        repo.addVehicle(new Vehicle("V104", "Sneha", LocalDate.of(2025, 6, 1),
                OptionalLong.of(20000), new Warranty(2, 40000, "STANDARD")));

        System.out.println("========== WARRANTY VALIDATION ==========\n");

        System.out.print("Enter number of vehicles to evaluate: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter evaluation date (yyyy-MM-dd): ");
        String evalDateStr = scanner.nextLine();
        LocalDate evaluationDate = LocalDate.parse(evalDateStr, formatter);

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter vehicle ID to evaluate: ");
            String vehicleId = scanner.nextLine();

            // Use Optional<Vehicle> from repository
            Optional<Vehicle> optionalVehicle = repo.findByVehicleId(vehicleId);

            if (optionalVehicle.isEmpty()) {
                System.out.println("\nVehicle: " + vehicleId);
                System.out.println("Warranty Status: VEHICLE NOT FOUND");
                System.out.println("Reason: Vehicle does not exist in records.");
                System.out.println();
                continue;
            }

            Vehicle vehicle = optionalVehicle.get();

            System.out.println("\nVehicle: " + vehicle.getVehicleId());

            // Validate odometer reading
            if (!vehicle.getCurrentOdometerReading().isPresent()) {
                System.out.println("Warranty Status: INVALID DATA");
                System.out.println("Reason: Odometer reading is missing.");
                System.out.println();
                continue;
            }

            long odometer = vehicle.getCurrentOdometerReading().getAsLong();
            if (odometer < 0) {
                System.out.println("Warranty Status: INVALID DATA");
                System.out.println("Reason: Odometer reading cannot be negative.");
                System.out.println();
                continue;
            }

            // Validate purchase date
            if (vehicle.getPurchaseDate().isAfter(evaluationDate)) {
                System.out.println("Warranty Status: INVALID DATA");
                System.out.println("Reason: Purchase date is in the future.");
                System.out.println();
                continue;
            }

            // Check if warranty information exists
            Warranty warranty = vehicle.getWarranty();
            if (warranty == null) {
                System.out.println("Warranty Status: DETAILS UNAVAILABLE");
                System.out.println("Reason: Warranty information not found.");
                System.out.println();
                continue;
            }

            // Calculate warranty expiry date
            LocalDate warrantyExpiry = vehicle.getPurchaseDate()
                    .plusYears(warranty.getDurationInYears());

            // Check if warranty is still active
            boolean isWithinTime = !evaluationDate.isAfter(warrantyExpiry);
            boolean isWithinKm = odometer <= warranty.getMaxCoveredKilometres();

            if (isWithinTime && isWithinKm) {
                // Warranty is active
                System.out.println("Warranty Status: ACTIVE");

                // Calculate remaining warranty period
                long remainingYears = evaluationDate.until(warrantyExpiry).getYears();
                long remainingMonths = evaluationDate.until(warrantyExpiry).getMonths() % 12;

                System.out.println("Remaining Time: " + remainingYears + " Year, " +
                        remainingMonths + " Months");
                System.out.println("Coverage: " + odometer + " / " +
                        warranty.getMaxCoveredKilometres() + " KM");
            } else {
                // Warranty has expired
                System.out.println("Warranty Status: EXPIRED");
                if (evaluationDate.isAfter(warrantyExpiry)) {
                    System.out.println("Reason: Warranty duration exceeded.");
                } else {
                    System.out.println("Reason: Odometer reading exceeds maximum covered kilometres.");
                }
            }

            System.out.println();
        }

        System.out.println("========================================");
        scanner.close();
    }
}
