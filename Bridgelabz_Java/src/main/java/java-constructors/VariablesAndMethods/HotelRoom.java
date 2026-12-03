/*
 * Problem: Hotel Room Management - Variables and Methods
 * Industry: Hospitality / Hotel
 * Concepts: Constructors, Instance Variables, Methods
 * Scenario: Create a HotelRoom class to manage hotel room details including room number, room type, price per night, and nights booked.
 * Methods to calculate total cost and display room details.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.VariablesAndMethods;

import java.util.Scanner;

class HotelRoom {
    // Instance variables
    private String roomNumber;
    private String roomType;
    private double pricePerNight;
    private int nightsBooked;

    // Constructor
    public HotelRoom(String roomNumber, String roomType, double pricePerNight, int nightsBooked) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.nightsBooked = nightsBooked;
    }

    // Instance method to calculate total cost
    public double calculateTotalCost() {
        return pricePerNight * nightsBooked;
    }

    // Instance method to display room details
    public void displayRoomDetails() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.println("Price Per Night: $" + pricePerNight);
        System.out.println("Nights Booked: " + nightsBooked);
        System.out.println("Total Cost: $" + calculateTotalCost());
    }
}

public class HotelRoom {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of hotel rooms to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        HotelRoom[] rooms = new HotelRoom[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Room " + (i + 1) + ":");
            System.out.print("Room Number: ");
            String roomNumber = scanner.nextLine();
            System.out.print("Room Type: ");
            String roomType = scanner.nextLine();
            System.out.print("Price Per Night: ");
            double pricePerNight = scanner.nextDouble();
            System.out.print("Nights Booked: ");
            int nightsBooked = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            rooms[i] = new HotelRoom(roomNumber, roomType, pricePerNight, nightsBooked);
        }

        System.out.println("\n========== HOTEL ROOM MANAGEMENT REPORT ==========");
        double totalRevenue = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nRoom " + (i + 1) + ":");
            rooms[i].displayRoomDetails();
            totalRevenue += rooms[i].calculateTotalCost();
        }

        System.out.println("\nTotal Revenue for All Rooms: $" + totalRevenue);

        scanner.close();
    }
}
