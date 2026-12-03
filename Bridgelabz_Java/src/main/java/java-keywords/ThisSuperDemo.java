
/*
 * Problem: This and Super Keywords Demo
 * Industry: Vehicle Management
 * Concepts: this, super
 * Scenario: A vehicle management system demonstrates 'this' and 'super' keywords.
 * 'this' refers to the current object instance.
 * 'super' refers to the parent class instance.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.javaKeywords;

import java.util.Scanner;

// Parent class - Vehicle
class Vehicle {
    protected String vehicleId;
    protected String make;
    protected String model;
    protected int year;

    public Vehicle(String vehicleId, String make, String model, int year) {
        this.vehicleId = vehicleId;      // 'this' refers to current object
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public void displayVehicleInfo() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }

    public void startEngine() {
        System.out.println("Vehicle engine starting...");
    }
}

// Child class - Car extends Vehicle
class Car extends Vehicle {
    private String fuelType;
    private int numberOfDoors;

    public Car(String vehicleId, String make, String model, int year,
               String fuelType, int numberOfDoors) {
        super(vehicleId, make, model, year); // 'super' calls parent class constructor
        this.fuelType = fuelType;          // 'this' refers to current Car object
        this.numberOfDoors = numberOfDoors;
    }

    // Override parent method - use super to call parent's method
    @Override
    public void displayVehicleInfo() {
        super.displayVehicleInfo();       // 'super' calls parent class method
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Number of Doors: " + numberOfDoors);
    }

    @Override
    public void startEngine() {
        super.startEngine();              // 'super' calls parent class method
        System.out.println("Car engine started with " + fuelType + " fuel.");
    }

    public void displayCarDetails() {
        System.out.println("=== Car Details ===");
        displayVehicleInfo();             // Calls overridden displayVehicleInfo()
    }
}

// Child class - Bike extends Vehicle
class Bike extends Vehicle {
    private String bikeType;
    private boolean hasHelmet;

    public Bike(String vehicleId, String make, String model, int year,
                String bikeType, boolean hasHelmet) {
        super(vehicleId, make, model, year); // 'super' calls parent class constructor
        this.bikeType = bikeType;           // 'this' refers to current Bike object
        this.hasHelmet = hasHelmet;
    }

    @Override
    public void displayVehicleInfo() {
        super.displayVehicleInfo();       // 'super' calls parent class method
        System.out.println("Bike Type: " + bikeType);
        System.out.println("Has Helmet: " + hasHelmet);
    }

    @Override
    public void startEngine() {
        super.startEngine();              // 'super' calls parent class method
        System.out.println("Bike engine started with kick start.");
    }

    public void displayBikeDetails() {
        System.out.println("=== Bike Details ===");
        displayVehicleInfo();             // Calls overridden displayVehicleInfo()
    }
}

public class ThisSuperDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of vehicles to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Vehicle[] vehicles = new Vehicle[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Vehicle " + (i + 1) + ":");
            System.out.print("Vehicle ID: ");
            String id = scanner.nextLine();
            System.out.print("Make: ");
            String make = scanner.nextLine();
            System.out.print("Model: ");
            String model = scanner.nextLine();
            System.out.print("Year: ");
            int year = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            System.out.print("Vehicle Type (1=Car, 2=Bike): ");
            int type = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (type == 1) {
                System.out.print("Fuel Type: ");
                String fuelType = scanner.nextLine();
                System.out.print("Number of Doors: ");
                int doors = scanner.nextInt();
                scanner.nextLine();
                vehicles[i] = new Car(id, make, model, year, fuelType, doors);
            } else if (type == 2) {
                System.out.print("Bike Type: ");
                String bikeType = scanner.nextLine();
                System.out.print("Has Helmet (true/false): ");
                boolean hasHelmet = scanner.nextBoolean();
                scanner.nextLine();
                vehicles[i] = new Bike(id, make, model, year, bikeType, hasHelmet);
            } else {
                System.out.println("Invalid type, creating generic vehicle.");
                vehicles[i] = new Vehicle(id, make, model, year);
            }
        }

        System.out.println("\n========== VEHICLE DETAILS ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nVehicle " + (i + 1) + ":");
            vehicles[i].displayVehicleInfo(); // Polymorphic call
            vehicles[i].startEngine();        // Polymorphic call
        }

        scanner.close();
    }
}
