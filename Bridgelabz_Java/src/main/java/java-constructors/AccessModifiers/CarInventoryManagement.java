/*
 * Problem: Car Inventory Management - Access Modifiers
 * Industry: Automotive / Car Dealership
 * Concepts: Constructors, Access Modifiers (private, public, protected)
 * Scenario: Create a Car class to manage car inventory including car ID, make, model, year, price, and availability.
 * Methods to check availability and display car details.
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
    private double price;
    private boolean available;

    // Public constructor - accessible from anywhere
    public Car(String carId, String make, String model, int year, double price, boolean available) {
        this.carId = carId;
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
        this.available = available;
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

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    // Public method to mark car as sold
    public void markAsSold() {
        if (available) {
            available = false;
            System.out.println("Car sold successfully: " + make + " " + model);
        } else {
            System.out.println("Car is already sold: " + make + " " + model);
        }
    }

    // Public method to display car details
    public void displayCarDetails() {
        System.out.println("Car ID: " + carId);
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Price: $" + price);
        System.out.println("Available: " + (available ? "Yes" : "No"));
    }
}

public class CarInventoryManagement {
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
            System.out.print("Price: ");
            double price = scanner.nextDouble();
            System.out.print("Available (true/false): ");
            boolean available = scanner.nextBoolean();
            scanner.nextLine(); // Consume newline

            cars[i] = new Car(carId, make, model, year, price, available);
        }

        System.out.println("\n========== CAR INVENTORY MANAGEMENT REPORT ==========");
        double totalInventoryValue = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nCar " + (i + 1) + ":");
            cars[i].displayCarDetails();
            if (cars[i].isAvailable()) {
                totalInventoryValue += cars[i].getPrice();
            }
        }

        System.out.println("\nTotal Available Inventory Value: $" + totalInventoryValue);

        scanner.close();
    }
}
