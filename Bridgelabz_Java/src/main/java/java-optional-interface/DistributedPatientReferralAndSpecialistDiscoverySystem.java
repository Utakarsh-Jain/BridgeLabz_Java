
/*
 * Problem 10: Distributed Patient Referral and Specialist Discovery System
 * Industry: Healthcare
 * Difficulty: Hard
 * Functional concepts: Optional, flatMap(), map(), filter(), orElseThrow(), orElseGet(),
 *                      OptionalInt, Stream API, Collectors, Function Composition
 * Scenario: A hospital network operates multiple branches with different specialists.
 * When a patient needs a specialist, find one at the preferred branch. If the branch
 * lacks a suitable specialist, the specialist is unavailable, or appointment slots are full,
 * search alternative branches.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java_optional_interface;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Scanner;
import java.util.stream.Collectors;

// HealthcarePatient class (separate name to avoid conflict)
class HealthcarePatient {
    private final String patientId;
    private final String name;
    private final String requiredSpecialization;
    private final String preferredBranchId;
    private final double maxTravelDistance;
    private final String insuranceProvider;
    private final boolean hasMedicalHistory;

    public HealthcarePatient(String patientId, String name, String requiredSpecialization,
                             String preferredBranchId, double maxTravelDistance,
                             String insuranceProvider, boolean hasMedicalHistory) {
        this.patientId = patientId;
        this.name = name;
        this.requiredSpecialization = requiredSpecialization;
        this.preferredBranchId = preferredBranchId;
        this.maxTravelDistance = maxTravelDistance;
        this.insuranceProvider = insuranceProvider;
        this.hasMedicalHistory = hasMedicalHistory;
    }

    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public String getRequiredSpecialization() { return requiredSpecialization; }
    public String getPreferredBranchId() { return preferredBranchId; }
    public double getMaxTravelDistance() { return maxTravelDistance; }
    public String getInsuranceProvider() { return insuranceProvider; }
    public boolean hasMedicalHistory() { return hasMedicalHistory; }
}

// Specialist class
class HealthcareSpecialist {
    private final String specialistId;
    private final String name;
    private final String specialization;
    private final int experienceYears;
    private final double fee;
    private final String availability; // AVAILABLE or UNAVAILABLE
    private final String acceptedInsurers;
    private final OptionalInt appointmentSlotId; // Optional

    public HealthcareSpecialist(String specialistId, String name, String specialization,
                                int experienceYears, double fee, String availability,
                                String acceptedInsurers, OptionalInt appointmentSlotId) {
        this.specialistId = specialistId;
        this.name = name;
        this.specialization = specialization;
        this.experienceYears = experienceYears;
        this.fee = fee;
        this.availability = availability;
        this.acceptedInsurers = acceptedInsurers;
        this.appointmentSlotId = appointmentSlotId;
    }

    public String getSpecialistId() { return specialistId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public int getExperienceYears() { return experienceYears; }
    public double getFee() { return fee; }
    public String getAvailability() { return availability; }
    public String getAcceptedInsurers() { return acceptedInsurers; }
    public OptionalInt getAppointmentSlotId() { return appointmentSlotId; }
}

// Branch class
class HealthcareBranch {
    private final String branchId;
    private final String name;
    private final double distance;
    private final List<HealthcareSpecialist> specialists;

    public HealthcareBranch(String branchId, String name, double distance,
                            List<HealthcareSpecialist> specialists) {
        this.branchId = branchId;
        this.name = name;
        this.distance = distance;
        this.specialists = specialists;
    }

    public String getBranchId() { return branchId; }
    public String getName() { return name; }
    public double getDistance() { return distance; }
    public List<HealthcareSpecialist> getSpecialists() { return specialists; }
}

// Patient repository
class HealthcarePatientRepository {
    private final List<HealthcarePatient> patients = new ArrayList<>();

    public void addPatient(HealthcarePatient patient) {
        patients.add(patient);
    }

    public Optional<HealthcarePatient> findById(String patientId) {
        return patients.stream()
                .filter(p -> p.getPatientId().equals(patientId))
                .findFirst();
    }
}

// Branch repository
class HealthcareBranchRepository {
    private final List<HealthcareBranch> branches = new ArrayList<>();

    public void addBranch(HealthcareBranch branch) {
        branches.add(branch);
    }

    public Optional<HealthcareBranch> findById(String branchId) {
        return branches.stream()
                .filter(b -> b.getBranchId().equals(branchId))
                .findFirst();
    }

    public List<HealthcareBranch> getAllBranches() {
        return new ArrayList<>(branches);
    }
}

public class DistributedPatientReferralAndSpecialistDiscoverySystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        HealthcarePatientRepository patientRepo = new HealthcarePatientRepository();
        HealthcareBranchRepository branchRepo = new HealthcareBranchRepository();

        // Pre-populate patients
        patientRepo.addPatient(new HealthcarePatient("P101", "Rahul", "CARDIOLOGY", "B101", 30.0,
                "HealthPlus", true));
        patientRepo.addPatient(new HealthcarePatient("P102", "Priya", "NEUROLOGY", "B102", 50.0,
                "CareSecure", false));
        patientRepo.addPatient(new HealthcarePatient("P103", "Arjun", "ORTHOPEDICS", "B103", 20.0,
                "HealthPlus", true));

        // Pre-populate branches with specialists
        List<HealthcareSpecialist> b101Specialists = new ArrayList<>();
        b101Specialists.add(new HealthcareSpecialist("SP101", "Dr. Kumar", "CARDIOLOGY", 15,
                1000.0, "Available", "HealthPlus", OptionalInt.of(101)));
        branchRepo.addBranch(new HealthcareBranch("B101", "Chennai Central", 5.0, b101Specialists));

        List<HealthcareSpecialist> b102Specialists = new ArrayList<>();
        b102Specialists.add(new HealthcareSpecialist("SP102", "Dr. Meera", "NEUROLOGY", 12,
                1500.0, "Unavailable", "CareSecure", OptionalInt.empty()));
        branchRepo.addBranch(new HealthcareBranch("B102", "Chennai North", 8.0, b102Specialists));

        List<HealthcareSpecialist> b103Specialists = new ArrayList<>();
        b103Specialists.add(new HealthcareSpecialist("SP103", "Dr. Arun", "ORTHOPEDICS", 18,
                1200.0, "Available", "HealthPlus", OptionalInt.of(201)));
        branchRepo.addBranch(new HealthcareBranch("B103", "Chennai South", 10.0, b103Specialists));

        List<HealthcareSpecialist> b104Specialists = new ArrayList<>();
        b104Specialists.add(new HealthcareSpecialist("SP104", "Dr. Ravi", "ORTHOPEDICS", 10,
                800.0, "Available", "HealthPlus", OptionalInt.of(301)));
        branchRepo.addBranch(new HealthcareBranch("B104", "Chennai West", 25.0, b104Specialists));

        System.out.println("========== SPECIALIST REFERRAL REPORT ==========\n");

        System.out.print("Enter number of patients: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        int totalPatients = 0;
        int preferredBranchReferrals = 0;
        int alternativeBranchReferrals = 0;
        int manualReferrals = 0;
        double totalFees = 0.0;
        int totalExperience = 0;
        int specialistCount = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("\nPatient " + (i + 1) + ":");
            System.out.print("Enter patient ID: ");
            String patientId = scanner.nextLine();

            // Stage 1: Find patient using Optional
            Optional<HealthcarePatient> optionalPatient = patientRepo.findById(patientId);

            if (optionalPatient.isEmpty()) {
                System.out.println("\nPatient: " + patientId);
                System.out.println("Referral Status: PATIENT NOT FOUND");
                System.out.println("Reason: Patient does not exist in records.");
                System.out.println("--------------------------------------------");
                continue;
            }

            HealthcarePatient patient = optionalPatient.get();
            totalPatients++;

            System.out.println("\nPatient: " + patient.getName());
            System.out.println("Required Specialization: " + patient.getRequiredSpecialization());
            System.out.println("Preferred Branch: " + patient.getPreferredBranchId());

            // Stage 2: Search preferred branch first
            Optional<HealthcareBranch> preferredBranch = branchRepo.findById(patient.getPreferredBranchId());

            Optional<HealthcareSpecialist> selectedSpecialist = Optional.empty();
            String branchName = "";

            if (preferredBranch.isPresent()) {
                HealthcareBranch branch = preferredBranch.get();
                branchName = branch.getName();

                // Find specialist matching specialization, availability, insurance, and slots
                Optional<HealthcareSpecialist> specialist = branch.getSpecialists().stream()
                        .filter(s -> s.getSpecialization().equalsIgnoreCase(
                                patient.getRequiredSpecialization()))
                        .filter(s -> s.getAvailability().equalsIgnoreCase("Available"))
                        .filter(s -> s.getAcceptedInsurers()
                                .contains(patient.getInsuranceProvider()))
                        .filter(s -> s.getAppointmentSlotId().isPresent())
                        .findFirst();

                if (specialist.isPresent()) {
                    selectedSpecialist = specialist;
                    preferredBranchReferrals++;
                } else {
                    System.out.println("Preferred Branch Status: NO AVAILABLE SPECIALIST");
                    System.out.println("Searching Alternative Branches...");
                }
            } else {
                System.out.println("Preferred Branch: NOT FOUND");
                System.out.println("Searching Alternative Branches...");
            }

            // Stage 3: If no specialist at preferred branch, search alternatives
            if (!selectedSpecialist.isPresent()) {
                Optional<HealthcareSpecialist> bestAlternative = branchRepo.getAllBranches().stream()
                        .filter(b -> !b.getBranchId().equals(patient.getPreferredBranchId()))
                        .filter(b -> b.getDistance() <= patient.getMaxTravelDistance())
                        .flatMap(b -> b.getSpecialists().stream()
                                .map(s -> new BranchSpecialistPair(b, s)))
                        .filter(pair -> pair.specialist.getSpecialization()
                                .equalsIgnoreCase(patient.getRequiredSpecialization()))
                        .filter(pair -> pair.specialist.getAvailability()
                                .equalsIgnoreCase("Available"))
                        .filter(pair -> pair.specialist.getAcceptedInsurers()
                                .contains(patient.getInsuranceProvider()))
                        .filter(pair -> pair.specialist.getAppointmentSlotId().isPresent())
                        // Choose shortest distance, then highest experience, then lowest fee
                        .max(Comparator
                                .comparingDouble((BranchSpecialistPair p) ->
                                        -p.branch.getDistance())
                                .thenComparing(p -> -p.specialist.getExperienceYears())
                                .thenComparingDouble(p -> p.specialist.getFee()))
                        .map(pair -> pair.specialist);

                if (bestAlternative.isPresent()) {
                    selectedSpecialist = bestAlternative;
                    branchName = branchRepo.getAllBranches().stream()
                            .filter(b -> b.getSpecialists().stream()
                                    .anyMatch(s -> s.getSpecialistId()
                                            .equals(bestAlternative.get().getSpecialistId())))
                            .findFirst()
                            .map(HealthcareBranch::getName)
                            .orElse("Unknown");
                    alternativeBranchReferrals++;
                } else {
                    manualReferrals++;
                    System.out.println("Referral Status: MANUAL REVIEW REQUIRED");
                    System.out.println("Reason: No suitable specialist found within travel limit.");
                    System.out.println("--------------------------------------------");
                    continue;
                }
            }

            // Stage 4: Display referral
            HealthcareSpecialist specialist = selectedSpecialist.get();
            System.out.println("Selected Branch: " + branchName);
            System.out.println("Selected Specialist: " + specialist.getName());
            System.out.println("Experience: " + specialist.getExperienceYears() + " Years");
            System.out.println("Consultation Fee: " + (int) specialist.getFee());
            // OptionalInt doesn't have map() in Java 8, use ifPresent/isPresent instead
            String slotStr = specialist.getAppointmentSlotId().isPresent()
                    ? String.valueOf(specialist.getAppointmentSlotId().getAsInt())
                    : "Not Assigned";
            System.out.println("Appointment Slot: " + slotStr);
            System.out.println("Referral Status: " +
                    (preferredBranchReferrals > 0 ? "PREFERRED BRANCH SUCCESS" :
                            "ALTERNATIVE BRANCH SUCCESS"));

            totalFees += specialist.getFee();
            totalExperience += specialist.getExperienceYears();
            specialistCount++;

            System.out.println("--------------------------------------------");
        }

        // Stage 5: Analytics using Stream API and Collectors
        System.out.println("\n========== REFERRAL ANALYTICS ==========");
        System.out.println("Total Patients: " + totalPatients);
        System.out.println("Preferred Branch Referrals: " + preferredBranchReferrals);
        System.out.println("Alternative Branch Referrals: " + alternativeBranchReferrals);
        System.out.println("Manual Referrals: " + manualReferrals);
        if (specialistCount > 0) {
            System.out.println("Average Specialist Experience: " +
                    String.format("%.1f", (double) totalExperience / specialistCount) + " Years");
        }
        System.out.println("Total Consultation Fees: " + (int) totalFees);

        System.out.println();
        scanner.close();
    }

    // Helper class to pair branch with specialist
    static class BranchSpecialistPair {
        HealthcareBranch branch;
        HealthcareSpecialist specialist;

        BranchSpecialistPair(HealthcareBranch branch, HealthcareSpecialist specialist) {
            this.branch = branch;
            this.specialist = specialist;
        }
    }
}
