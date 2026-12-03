
/*
Problem 2: Hospital Appointment Eligibility Engine
Industry: Healthcare
Difficulty: Easy
Functional concepts: Predicate, Function, BiPredicate, Method References
Scenario: A hospital wants to automate its appointment eligibility system.
All inputs are taken from the user.
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.BiPredicate;
import java.util.function.Function;

// Data model: Patient ID; Patient Name; Age; Priority Level (CRITICAL / HIGH / NORMAL); Insurance Status; Consultation Fee; Available Medical Budget
class Patient {
    private final String patientId;
    private final String patientName;
    private final int age;
    private final String priorityLevel; // CRITICAL, HIGH, NORMAL
    private final boolean hasValidInsurance;
    private final double consultationFee;
    private final double availableMedicalBudget;

    public Patient(String patientId, String patientName, int age, String priorityLevel,
                   boolean hasValidInsurance, double consultationFee, double availableMedicalBudget) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.priorityLevel = priorityLevel;
        this.hasValidInsurance = hasValidInsurance;
        this.consultationFee = consultationFee;
        this.availableMedicalBudget = availableMedicalBudget;
    }

    public String getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public int getAge() { return age; }
    public String getPriorityLevel() { return priorityLevel; }
    public boolean hasValidInsurance() { return hasValidInsurance; }
    public double getConsultationFee() { return consultationFee; }
    public double getAvailableMedicalBudget() { return availableMedicalBudget; }
}

// Custom functional interface: accepts a patient and returns a boolean
@FunctionalInterface
interface EligibilityChecker {
    boolean isEligible(Patient patient);
}

public class AppointmentEligibilityEngine {

    // Eligibility rules:
    // CRITICAL patients are always eligible;
    // HIGH priority patients are eligible if they have valid insurance;
    // NORMAL patients are eligible only if they are above 18 and have valid insurance.
    public static final EligibilityChecker ELIGIBILITY_CHECKER = patient -> {
        String priority = patient.getPriorityLevel();
        if ("CRITICAL".equalsIgnoreCase(priority)) {
            return true;
        } else if ("HIGH".equalsIgnoreCase(priority)) {
            return patient.hasValidInsurance();
        } else if ("NORMAL".equalsIgnoreCase(priority)) {
            return patient.getAge() > 18 && patient.hasValidInsurance();
        }
        return false;
    };

    // Function: Calculate payable amount: insured patients receive a 40% discount; uninsured patients pay full amount
    public static final Function<Patient, Double> PAYABLE_AMOUNT_CALCULATOR = patient ->
        patient.hasValidInsurance() ? patient.getConsultationFee() * 0.6 : patient.getConsultationFee();

    // BiPredicate: Verify whether the patient can afford the payable amount based on their available medical budget
    public static final BiPredicate<Patient, Double> CAN_AFFORD = (patient, payableAmount) ->
        patient.getAvailableMedicalBudget() >= payableAmount;

    // Validates patient constraints
    public static boolean isValid(Patient patient) {
        if (patient.getPatientId() == null || patient.getPatientId().trim().isEmpty()) {
            System.out.println("Error: Patient ID cannot be empty.");
            return false;
        }
        if (patient.getAge() < 0) {
            System.out.println("Error: Patient age cannot be negative.");
            return false;
        }
        if (patient.getConsultationFee() <= 0) {
            System.out.println("Error: Consultation fee must be positive.");
            return false;
        }
        if (!"CRITICAL".equalsIgnoreCase(patient.getPriorityLevel()) &&
            !"HIGH".equalsIgnoreCase(patient.getPriorityLevel()) &&
            !"NORMAL".equalsIgnoreCase(patient.getPriorityLevel())) {
            System.out.println("Error: Invalid priority level. Must be CRITICAL, HIGH, or NORMAL.");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Patient> patients = new ArrayList<>();

        System.out.print("Enter number of patients: ");
        int numPatients = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < numPatients; i++) {
            System.out.println("\nPatient " + (i + 1) + ":");
            System.out.print("Enter Patient ID: ");
            String patientId = scanner.nextLine();
            System.out.print("Enter Patient Name: ");
            String patientName = scanner.nextLine();
            System.out.print("Enter Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Priority Level (CRITICAL/HIGH/NORMAL): ");
            String priorityLevel = scanner.nextLine();
            System.out.print("Has Valid Insurance? (true/false): ");
            boolean hasValidInsurance = scanner.nextBoolean();
            scanner.nextLine();
            System.out.print("Enter Consultation Fee: ");
            double consultationFee = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Enter Available Medical Budget: ");
            double availableMedicalBudget = scanner.nextDouble();
            scanner.nextLine();

            patients.add(new Patient(patientId, patientName, age, priorityLevel,
                hasValidInsurance, consultationFee, availableMedicalBudget));
        }

        System.out.println("\n========== HOSPITAL APPOINTMENT ELIGIBILITY ENGINE ==========");
        System.out.println();

        for (Patient patient : patients) {
            if (!isValid(patient)) {
                continue;
            }

            boolean eligible = ELIGIBILITY_CHECKER.isEligible(patient);
            double payableAmount = PAYABLE_AMOUNT_CALCULATOR.apply(patient);
            boolean canAfford = CAN_AFFORD.test(patient, payableAmount);

            if (eligible && canAfford) {
                System.out.println(patient.getPatientId() + " - " + patient.getPatientName() +
                                   " - ELIGIBLE - Payable: " + String.format("%.1f", payableAmount));
            } else if (eligible && !canAfford) {
                System.out.println(patient.getPatientId() + " - " + patient.getPatientName() +
                                   " - REJECTED - Reason: Insufficient Budget");
            } else {
                System.out.println(patient.getPatientId() + " - " + patient.getPatientName() +
                                   " - REJECTED - Reason: Not Eligible");
            }
        }

        System.out.println();
        System.out.println("=============================================================");
        scanner.close();
    }
}
