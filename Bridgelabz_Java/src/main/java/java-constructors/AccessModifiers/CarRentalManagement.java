/*
 * Problem: Car Rental Management - Access Modifiers
 * Industry: Transportation / Car Rental
 * Concepts: Constructors, Access Modifiers (private, public, protected)
 * Scenario: Create a Car class to manage car rental information including car ID, make, model, year, and daily rate.
 * Methods to calculate rental cost and display car details.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.AccessModifiers;

import java.util.Scanner;

class Car {
    // Private fields - encapsulation
    private String carId;
    private String make;
    private String model;
    private int year;
    private double dailyRate;
    private boolean isAvailable;

    // Public constructor - accessible from anywhere
    public Car(String carId, String make, String model, int year, double dailyRate, boolean isAvailable) {
        this.carId = carId;
        this.make = make;
        this.model = model;
        this.year = year;
        this.dailyRate = dailyRate;
        this.isAvailable = isAvailable;
    }

    // Public methods - accessible from anywhere
    public String getCarId() {
        return carId;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    // Public method to rent car
    public void rentCar() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("Car rented successfully: " + make + " " + model);
        } else {
            System.out.println("Car is not available: " + make + " " + model);
        }
    }

    // Method to return car
    public void returnCar() {
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("Car returned successfully: " + make + " " + model);
        } else {
            System.out.println("Car is already available: " + make + " " + model);
        }
    }

    // Method to calculate rental cost
    public double calculateRentalCost(int days) {
        return dailyRate * days;
    }

    // Public method to display car details
    public void displayCarDetails() {
        System.out.println("Car ID: " + carId);
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Daily Rate: $" + dailyRate);
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
    }
}

public class CarRentalManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of cars to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Car[] cars = new Car[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Car " + (i + 1) + ":");
            System.out.print("Car ID: ");
            String carId = scanner.nextLine();
            System.out.print("Make: ");
            String make = scanner.nextLine();
            System.out.print("Model: ");
            String model = scanner.nextLine();
            System.out.print("Year: ");
            int year = scanner.nextInt();
            System.out.print("Daily Rate: ");
            double dailyRate = scanner.nextDouble();
            System.out.print("Available (true/false): ");
            boolean isAvailable = scanner.nextBoolean();
            scanner.nextLine(); // Consume newline

            cars[i] = new Car(carId, make, model, year, dailyRate, isAvailable);
        }

        System.out.println("\n========== CAR RENTAL MANAGEMENT REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nCar " + (i + 1) + ":");
            cars[i].displayCarDetails();
        }

        // Demonstrate rent and return operations
        System.out.print("\nEnter car index to rent (1-" + n + "): ");
        int index = scanner.nextInt() - 1;
        if (index >= 0 && index < n) {
            cars[index].rentCar();
        }

        System.out.print("Enter car index to return (1-" + n + "): ");
        int returnIndex = scanner.nextInt() - 1;
        if (returnIndex >= 0 && returnIndex < n) {
            cars[returnIndex].returnCar();
        }

        System.out.println("\n========== UPDATED CAR STATUS ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nCar " + (i + 1) + ":");
            cars[i].displayCarDetails();
        }

        scanner.close();
    }
}
