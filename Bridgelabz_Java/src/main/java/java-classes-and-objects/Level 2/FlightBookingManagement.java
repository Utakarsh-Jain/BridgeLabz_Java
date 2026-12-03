/*
 * Problem: Flight Booking Management - Level 2
 * Industry: Travel / Aviation
 * Concepts: Classes, Objects, Encapsulation
 * Scenario: Create a Flight class to manage flight information including flight ID, airline, destination, departure time, and available seats.
 * Methods to book seats and display flight details.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.classes-and-objects.Level 2;

import java.util.Scanner;

class Flight {
    // Encapsulated fields - private to protect data
    private String flightId;
    private String airline;
    private String destination;
    private String departureTime;
    private int availableSeats;

    // Parameterized constructor
    public Flight(String flightId, String airline, String destination, String departureTime, int availableSeats) {
        this.flightId = flightId;
        this.airline = airline;
        this.destination = destination;
        this.departureTime = departureTime;
        this.availableSeats = availableSeats;
    }

    // Getter methods - controlled access to encapsulated fields
    public String getFlightId() {
        return flightId;
    }

    public String getAirline() {
        return airline;
    }

    public String getDestination() {
        return destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    // Method to book seats
    public void bookSeats(int numberOfSeats) {
        if (numberOfSeats > 0 && numberOfSeats <= availableSeats) {
            availableSeats -= numberOfSeats;
            System.out.println("Booked " + numberOfSeats + " seats on flight " + flightId);
        } else {
            System.out.println("Cannot book " + numberOfSeats + " seats. Available seats: " + availableSeats);
        }
    }

    // Method to display flight details
    public void displayFlightDetails() {
        System.out.println("Flight ID: " + flightId);
        System.out.println("Airline: " + airline);
        System.out.println("Destination: " + destination);
        System.out.println("Departure Time: " + departureTime);
        System.out.println("Available Seats: " + availableSeats);
    }
}

public class FlightBookingManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of flights to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Flight[] flights = new Flight[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Flight " + (i + 1) + ":");
            System.out.print("Flight ID: ");
            String flightId = scanner.nextLine();
            System.out.print("Airline: ");
            String airline = scanner.nextLine();
            System.out.print("Destination: ");
            String destination = scanner.nextLine();
            System.out.print("Departure Time: ");
            String departureTime = scanner.nextLine();
            System.out.print("Available Seats: ");
            int availableSeats = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            flights[i] = new Flight(flightId, airline, destination, departureTime, availableSeats);
        }

        System.out.println("\n========== FLIGHT BOOKING MANAGEMENT REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nFlight " + (i + 1) + ":");
            flights[i].displayFlightDetails();
        }

        // Demonstrate seat booking
        System.out.print("\nEnter flight index to book seats (1-" + n + "): ");
        int index = scanner.nextInt() - 1;
        if (index >= 0 && index < n) {
            System.out.print("Enter number of seats to book: ");
            int seatsToBook = scanner.nextInt();
            flights[index].bookSeats(seatsToBook);
        }

        System.out.println("\n========== UPDATED FLIGHT DETAILS ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nFlight " + (i + 1) + ":");
            flights[i].displayFlightDetails();
        }

        scanner.close();
    }
}
