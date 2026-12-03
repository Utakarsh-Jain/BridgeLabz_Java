
/*
 * Problem 2: Patient Medical Record Retrieval
 * Industry: Healthcare
 * Difficulty: Easy
 * Functional concepts: Optional, map(), filter(), orElse(), orElseThrow()
 * Scenario: A hospital maintains electronic medical records. A patient may exist in the hospital database
 * without having a diagnosis recorded yet. Retrieve the latest diagnosis while distinguishing missing patients
 * from missing medical data.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java_optional_interface;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

// Medical Record class
class MedicalRecord {
    private final String latestDiagnosis;
    private final String doctorName;

    public MedicalRecord(String latestDiagnosis, String doctorName) {
        this.latestDiagnosis = latestDiagnosis;
        this.doctorName = doctorName;
    }

    public String getLatestDiagnosis() { return latestDiagnosis; }
    public String getDoctorName() { return doctorName; }
}

// Patient class
class Patient {
    private final String patientId;
    private final String patientName;
    private final int age;
    private final MedicalRecord medicalRecord; // Can be null if no record

    public Patient(String patientId, String patientName, int age, MedicalRecord medicalRecord) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.medicalRecord = medicalRecord;
    }

    public String getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public int getAge() { return age; }
    public MedicalRecord getMedicalRecord() { return medicalRecord; }
}

// Repository to find patient by ID using Optional
class PatientRepository {
    private final List<Patient> patients = new ArrayList<>();

    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    public Optional<Patient> findByPatientId(String patientId) {
        return patients.stream()
                .filter(p -> p.getPatientId().equals(patientId))
                .findFirst();
    }
}

// Custom exception for patient not found
class PatientNotFoundException extends RuntimeException {
    public PatientNotFoundException(String message) {
        super(message);
    }
}

public class PatientMedicalRecordRetrieval {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PatientRepository repo = new PatientRepository();

        // Pre-populate sample patients
        repo.addPatient(new Patient("P101", "Rahul", 25,
                new MedicalRecord("Diabetes", "Dr. Smith")));
        repo.addPatient(new Patient("P102", "Sneha", 16,
                new MedicalRecord("Fever", "Dr. Jones")));
        repo.addPatient(new Patient("P103", "Arjun", 45,
                null)); // No medical record
        repo.addPatient(new Patient("P104", "Kiran", 32,
                new MedicalRecord("Hypertension", "Dr. Lee")));

        System.out.println("========== MEDICAL RECORD SEARCH ==========\n");

        System.out.print("Enter number of searches: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter patient ID to search: ");
            String patientId = scanner.nextLine();

            // Validate patient ID
            if (patientId == null || patientId.trim().isEmpty()) {
                System.out.println("Error: Patient ID cannot be empty.");
                continue;
            }

            // Use Optional<Patient> from repository
            Optional<Patient> optionalPatient = repo.findByPatientId(patientId);

            // Use orElseThrow() to throw exception if patient does not exist
            Patient patient;
            try {
                patient = optionalPatient.orElseThrow(() ->
                        new PatientNotFoundException("Patient not found: " + patientId));
            } catch (PatientNotFoundException e) {
                System.out.println("\nPatient ID: " + patientId);
                System.out.println("Status: ERROR");
                System.out.println("Reason: " + e.getMessage());
                System.out.println();
                continue;
            }

            System.out.println("\nPatient ID: " + patient.getPatientId());
            System.out.println("Name: " + patient.getPatientName());

            // Check age filter - filter() to retrieve only patients above 18
            if (patient.getAge() < 18) {
                System.out.println("Status: FILTERED");
                System.out.println("Reason: Patient is below 18 years.");
                continue;
            }

            // Use map() to retrieve medical record, then another map to retrieve diagnosis
            // map() transforms Optional<Patient> -> Optional<MedicalRecord> -> Optional<String>
            String diagnosis = Optional.ofNullable(patient)
                    .map(Patient::getMedicalRecord)           // Optional<MedicalRecord>
                    .map(MedicalRecord::getLatestDiagnosis)   // Optional<String>
                    .orElse("Diagnosis not available");        // orElse() for fallback

            System.out.println("Diagnosis: " + diagnosis);
            System.out.println("Status: PATIENT FOUND");
            System.out.println();
        }

        System.out.println("========================================");
        scanner.close();
    }
}
