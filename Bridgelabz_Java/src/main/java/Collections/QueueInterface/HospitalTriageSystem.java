
/*
 * Hospital Triage System
 * Simulate a hospital triage system using a PriorityQueue where patients with higher severity are treated first.
 * Input is taken from the user.
 *
 * Concepts: PriorityQueue, Comparator, Scanner
 */

package main.java.Collections.QueueInterface;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Scanner;

public class HospitalTriageSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // PriorityQueue sorted by severity in descending order (highest severity first)
        PriorityQueue<Patient> triageQueue = new PriorityQueue<>(
            new Comparator<Patient>() {
                @Override
                public int compare(Patient p1, Patient p2) {
                    return Integer.compare(p2.severity, p1.severity); // Higher severity = higher priority
                }
            }
        );

        System.out.print("Enter number of patients: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        // Read patient details from user
        for (int i = 0; i < n; i++) {
            System.out.print("Enter patient name: ");
            String name = scanner.nextLine();
            System.out.print("Enter severity (1-10): ");
            int severity = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            triageQueue.add(new Patient(name, severity)); // Add patient to priority queue
        }

        System.out.println("\nHospital Triage System - Treatment Order:");

        // Treat patients in priority order (highest severity first)
        while (!triageQueue.isEmpty()) {
            Patient next = triageQueue.poll(); // Remove and return highest priority patient
            System.out.println("Treating: " + next.name + " (Severity: " + next.severity + ")");
        }

        scanner.close(); // Release scanner resources
    }
}

// Patient class representing a patient with name and severity level
class Patient {
    String name;     // Patient name
    int severity;    // Severity level (1-10, higher = more urgent)

    Patient(String name, int severity) {
        this.name = name;
        this.severity = severity;
    }

    @Override
    public String toString() {
        return name;
    }
}
