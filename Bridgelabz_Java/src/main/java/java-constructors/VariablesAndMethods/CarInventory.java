/*
 * Problem: Car Inventory Management - Variables and Methods
 * Industry: Automotive / Car Dealership
 * Concepts: Constructors, Instance Variables, Methods
 * Scenario: Create a Car class to manage car inventory including car ID, make, model, year, price, and mileage.
 * Methods to calculate depreciation value and display car details.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.constructors.VariablesAndMethods;

import java.util.Scanner;

class CarInventory {
    // Instance variables
    private String carId;
    private String make;
    private String model;
    private int year;
    private double price;
    private int mileage;

    // Constructor
    public CarInventory(String carId, String make, String model, int year, double price, int mileage) {
        this.carId = carId;
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
        this.mileage = mileage;
    }

    // Instance method to calculate depreciation (10% per year from 2024)
    public double calculateDepreciation() {
        int yearsOld = 2024 - year;
        return price * 0.10 * yearsOld;
    }

    // Instance method to calculate current value
    public double calculateCurrentValue() {
        return price - calculateDepreciation();
    }

    // Instance method to display car details
    public void displayCarDetails() {
        System.out.println("Car ID: " + carId);
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Price: $" + price);
        System.out.println("Mileage: " + mileage + " miles");
        System.out.println("Depreciation: $" + calculateDepreciation());
        System.out.println("Current Value: $" + calculateCurrentValue());
    }
}

public class CarInventory {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of cars to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        CarInventory[] cars = new CarInventory[n];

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
            System.out.print("Mileage: ");
            int mileage = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            cars[i] = new CarInventory(carId, make, model, year, price, mileage);
        }

        System.out.println("\n========== CAR INVENTORY MANAGEMENT REPORT ==========");
        double totalCurrentValue = 0;
        for (int i = 0; i < n; i++) {
            System.out.println("\nCar " + (i + 1) + ":");
            cars[i].displayCarDetails();
            totalCurrentValue += cars[i].calculateCurrentValue();
        }

        System.out.println("\nTotal Current Value of All Cars: $" + totalCurrentValue);

        scanner.close();
    }
}
