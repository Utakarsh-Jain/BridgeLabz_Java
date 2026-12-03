/*
 * Problem: Car Rental Management - Variables and Methods
 * Industry: Transportation / Car Rental
 * Concepts: Constructors, Instance Variables, Methods
 * Scenario: Create a CarRental class to manage car rental details including rental ID, customer name, car model, rental days, and daily rate.
 * Methods to calculate total rental cost and display rental details.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.VariablesAndMethods;

import java.util.Scanner;

class CarRental {
    // Instance variables
    private String rentalId;
    private String customerName;
    private String carModel;
    private int rentalDays;
    private double dailyRate;

    // Constructor
    public CarRental(String rentalId, String customerName, String carModel, int rentalDays, double dailyRate) {
        this.rentalId = rentalId;
        this.customerName = customerName;
        this.carModel = carModel;
        this.rentalDays = rentalDays;
        this.dailyRate = dailyRate;
    }

    // Instance method to calculate total rental cost
    public double calculateTotalCost() {
        return rentalDays * dailyRate;
    }

    // Instance method to display rental details
    public void displayRentalDetails() {
        System.out.println("Rental ID: " + rentalId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Car Model: " + carModel);
        System.out.println("Rental Days: " + rentalDays);
        System.out.println("Daily Rate: $" + dailyRate);
        System.out.println("Total Cost: $" + calculateTotalCost());
    }
}

public class CarRental {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of car rentals to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        CarRental[] rentals = new CarRental[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Rental " + (i + 1) + ":");
            System.out.print("Rental ID: ");
            String rentalId = scanner.nextLine();
            System.out.print("Customer Name: ");
            String customerName = scanner.nextLine();
            System.out.print("Car Model: ");
            String carModel = scanner.nextLine();
            System.out.print("Rental Days: ");
            int rentalDays = scanner.nextInt();
            System.out.print("Daily Rate: ");
            double dailyRate = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            rentals[i] = new CarRental(rentalId, customerName, carModel, rentalDays, dailyRate);
        }

        System.out.println("\n========== CAR RENTAL MANAGEMENT REPORT ==========");
        double totalRentalCost = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nRental " + (i + 1) + ":");
            rentals[i].displayRentalDetails();
            totalRentalCost += rentals[i].calculateTotalCost();
        }

        System.out.println("\nTotal Rental Cost for All Rentals: $" + totalRentalCost);

        scanner.close();
    }
}
