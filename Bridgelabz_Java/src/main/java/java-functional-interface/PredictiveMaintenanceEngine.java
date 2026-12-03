
/*
Problem 7: Industrial Equipment Predictive Maintenance
Industry: Manufacturing
Difficulty: Medium
Functional concepts: ToIntFunction, ToDoubleFunction, IntPredicate, Custom Functional Interface, Function Composition
Scenario: A manufacturing plant wants to predict which machines require immediate maintenance.
All inputs are taken from the user.
*/

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.function.IntPredicate;
import java.util.function.ToDoubleFunction;

// Data model: Machine ID; Temperature; Vibration Level; Operating Hours; Last Maintenance Date;
// Machine Load Percentage; Failure Count
class Machine {
    private final String machineId;
    private final double temperature;
    private final double vibrationLevel;
    private final int operatingHours;
    private final LocalDate lastMaintenanceDate;
    private final double machineLoadPercentage;
    private final int failureCount;

    public Machine(String machineId, double temperature, double vibrationLevel, int operatingHours,
                   LocalDate lastMaintenanceDate, double machineLoadPercentage, int failureCount) {
        this.machineId = machineId;
        this.temperature = temperature;
        this.vibrationLevel = vibrationLevel;
        this.operatingHours = operatingHours;
        this.lastMaintenanceDate = lastMaintenanceDate;
        this.machineLoadPercentage = machineLoadPercentage;
        this.failureCount = failureCount;
    }

    public String getMachineId() { return machineId; }
    public double getTemperature() { return temperature; }
    public double getVibrationLevel() { return vibrationLevel; }
    public int getOperatingHours() { return operatingHours; }
    public LocalDate getLastMaintenanceDate() { return lastMaintenanceDate; }
    public double getMachineLoadPercentage() { return machineLoadPercentage; }
    public int getFailureCount() { return failureCount; }
}

// Custom functional interface: accepts machine sensor data and returns a maintenance recommendation
@FunctionalInterface
interface MaintenanceStrategy {
    String recommend(Machine machine);
}

public class PredictiveMaintenanceEngine {

    // ToDoubleFunction: Calculate machine health score (start at 100, subtract penalties)
    public static final ToDoubleFunction<Machine> HEALTH_SCORE_CALCULATOR = machine -> {
        double score = 100.0;
        if (machine.getTemperature() > 80) score -= 20;
        if (machine.getVibrationLevel() > 7.0) score -= 25;
        if (machine.getOperatingHours() > 5000) score -= 15;
        if (machine.getMachineLoadPercentage() > 90) score -= 20;
        if (machine.getFailureCount() > 2) score -= 20;
        return Math.max(0, score); // Health score cannot fall below zero
    };

    // IntPredicate: Determine whether the machine requires emergency maintenance based on health score
    public static final IntPredicate REQUIRES_EMERGENCY_MAINTENANCE = score -> score < 50;

    // Function: Classify recommendations: score above 75 NORMAL; 50–75 SCHEDULED; below 50 IMMEDIATE
    public static final Function<Double, String> RECOMMENDATION_CLASSIFIER = score -> {
        if (score > 75) return "NORMAL";
        if (score >= 50) return "SCHEDULED MAINTENANCE";
        return "IMMEDIATE MAINTENANCE";
    };

    // MaintenanceStrategy: Composed strategy using health score and classifier
    public static final MaintenanceStrategy MAINTENANCE_STRATEGY = machine -> {
        double score = HEALTH_SCORE_CALCULATOR.applyAsDouble(machine);
        return RECOMMENDATION_CLASSIFIER.apply(score);
    };

    // Validates machine constraints
    public static boolean isValid(Machine machine) {
        if (machine.getMachineId() == null || machine.getMachineId().trim().isEmpty()) {
            System.out.println("Error: Machine ID cannot be empty.");
            return false;
        }
        if (machine.getTemperature() < 0 || machine.getVibrationLevel() < 0 ||
            machine.getMachineLoadPercentage() < 0 || machine.getFailureCount() < 0) {
            System.out.println("Error: Sensor values cannot be negative.");
            return false;
        }
        if (machine.getLastMaintenanceDate() != null &&
            machine.getLastMaintenanceDate().isAfter(java.time.LocalDate.now())) {
            System.out.println("Error: Maintenance date cannot be in the future.");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        List<Machine> machines = new ArrayList<>();

        System.out.print("Enter number of machines: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nMachine " + (i + 1) + ":");
            System.out.print("Enter Machine ID: ");
            String machineId = scanner.nextLine();
            System.out.print("Enter Temperature (°C): ");
            double temperature = scanner.nextDouble();
            System.out.print("Enter Vibration Level: ");
            double vibrationLevel = scanner.nextDouble();
            System.out.print("Enter Operating Hours: ");
            int operatingHours = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Last Maintenance Date (yyyy-MM-dd): ");
            LocalDate lastMaintenanceDate = LocalDate.parse(scanner.nextLine(), formatter);
            System.out.print("Enter Machine Load Percentage: ");
            double machineLoadPercentage = scanner.nextDouble();
            System.out.print("Enter Failure Count: ");
            int failureCount = scanner.nextInt();
            scanner.nextLine();

            machines.add(new Machine(machineId, temperature, vibrationLevel, operatingHours,
                lastMaintenanceDate, machineLoadPercentage, failureCount));
        }

        System.out.println("\n========== INDUSTRIAL EQUIPMENT PREDICTIVE MAINTENANCE ==========");
        System.out.println();

        // Filter valid machines
        List<Machine> validMachines = new ArrayList<>();
        for (Machine machine : machines) {
            if (isValid(machine)) {
                validMachines.add(machine);
            }
        }

        // Sort machines based on health score in ascending order
        validMachines.sort((m1, m2) -> Double.compare(
            HEALTH_SCORE_CALCULATOR.applyAsDouble(m1),
            HEALTH_SCORE_CALCULATOR.applyAsDouble(m2)
        ));

        for (Machine machine : validMachines) {
            double score = HEALTH_SCORE_CALCULATOR.applyAsDouble(machine);
            String recommendation = MAINTENANCE_STRATEGY.recommend(machine);

            System.out.println("Machine: " + machine.getMachineId());
            System.out.println("Health Score: " + (int) score);
            System.out.println("Recommendation: " + recommendation);
            System.out.println();
        }

        System.out.println("=================================================================");
        scanner.close();
    }
}
