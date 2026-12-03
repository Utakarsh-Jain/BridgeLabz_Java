/*
 * Problem: Hospital Patient Management - Level 2
 * Industry: Healthcare
 * Concepts: Classes, Objects, Encapsulation, Constructors
 * Scenario: Create a Patient class to manage patient information including patient ID, name, age, diagnosis, and admission date.
 * Methods to update diagnosis and display patient details.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.classes-and-objects.Level 2;

import java.util.Scanner;

class Patient {
    // Encapsulated fields - private to protect data
    private String patientId;
    private String patientName;
    private int age;
    private String diagnosis;
    private String admissionDate;

    // Parameterized constructor
    public Patient(String patientId, String patientName, int age, String diagnosis, String admissionDate) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.diagnosis = diagnosis;
        this.admissionDate = admissionDate;
    }

    // Getter methods - controlled access to encapsulated fields
    public String getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public int getAge() {
        return age;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }

    // Method to update diagnosis
    public void updateDiagnosis(String newDiagnosis) {
        this.diagnosis = newDiagnosis;
        System.out.println("Diagnosis updated successfully for patient: " + patientName);
    }

    // Method to display patient details
    public void displayPatientDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Admission Date: " + admissionDate);
    }
}

public class HospitalPatientManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of patients to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Patient[] patients = new Patient[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Patient " + (i + 1) + ":");
            System.out.print("Patient ID: ");
            String patientId = scanner.nextLine();
            System.out.print("Patient Name: ");
            String patientName = scanner.nextLine();
            System.out.print("Age: ");
            int age = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            System.out.print("Diagnosis: ");
            String diagnosis = scanner.nextLine();
            System.out.print("Admission Date (YYYY-MM-DD): ");
            String admissionDate = scanner.nextLine();

            patients[i] = new Patient(patientId, patientName, age, diagnosis, admissionDate);
        }

        System.out.println("\n========== HOSPITAL PATIENT MANAGEMENT REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nPatient " + (i + 1) + ":");
            patients[i].displayPatientDetails();
        }

        // Demonstrate diagnosis update
        System.out.print("\nEnter patient index to update diagnosis (1-" + n + "): ");
        int index = scanner.nextInt() - 1;
        scanner.nextLine(); // Consume newline
        if (index >= 0 && index < n) {
            System.out.print("Enter new diagnosis: ");
            String newDiagnosis = scanner.nextLine();
            patients[index].updateDiagnosis(newDiagnosis);
        }

        System.out.println("\n========== UPDATED PATIENT DETAILS ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nPatient " + (i + 1) + ":");
            patients[i].displayPatientDetails();
        }

        scanner.close();
    }
}
