/*
 * Problem: Vehicle Management System - Assisted Problems
 * Industry: Automotive / Transportation
 * Concepts: Constructors, Inheritance, Method Overriding
 * Scenario: Create a Vehicle class as parent and derive Car, Bike, and Truck classes.
 * Each vehicle type has different attributes and behaviors.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.inheritance.AssistedProblems;

import java.util.Scanner;

// Parent class - Vehicle
class VehicleAndTransportSystem {
    protected String vehicleId;
    protected String make;
    protected String model;
    protected int year;
    protected double price;

    public VehicleAndTransportSystem(String vehicleId, String make, String model, int year, double price) {
        this.vehicleId = vehicleId;
        this.make = make;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    public void displayVehicleDetails() {
        System.out.println("Vehicle ID: " + vehicleId);
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Price: $" + price);
    }

    public void startEngine() {
        System.out.println("Vehicle engine starting...");
    }
}

// Child class - Car extends VehicleAndTransportSystem
class Car extends VehicleAndTransportSystem {
    private String fuelType;
    private int numberOfDoors;

    public Car(String vehicleId, String make, String model, int year, double price, String fuelType, int numberOfDoors) {
        super(vehicleId, make, model, year, price);
        this.fuelType = fuelType;
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void startEngine() {
        super.startEngine();
        System.out.println("Car engine started with " + fuelType + " fuel.");
    }

    public void displayCarDetails() {
        displayVehicleDetails();
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}

// Child class - Bike extends VehicleAndTransportSystem
class Bike extends VehicleAndTransportSystem {
    private String bikeType;
    private boolean hasHelmet;

    public Bike(String vehicleId, String make, String model, int year, double price, String bikeType, boolean hasHelmet) {
        super(vehicleId, make, model, year, price);
        this.bikeType = bikeType;
        this.hasHelmet = hasHelmet;
    }

    @Override
    public void startEngine() {
        super.startEngine();
        System.out.println("Bike engine started with kick start.");
    }

    public void displayBikeDetails() {
        displayVehicleDetails();
        System.out.println("Bike Type: " + bikeType);
        System.out.println("Has Helmet: " + hasHelmet);
    }
}

// Child class - Truck extends VehicleAndTransportSystem
class Truck extends VehicleAndTransportSystem {
    private double loadCapacity;
    private String truckType;

    public Truck(String vehicleId, String make, String model, int year, double price, double loadCapacity, String truckType) {
        super(vehicleId, make, model, year, price);
        this.loadCapacity = loadCapacity;
        this.truckType = truckType;
    }

    @Override
    public void startEngine() {
        super.startEngine();
        System.out.println("Truck engine started with diesel fuel.");
    }

    public void displayTruckDetails() {
        displayVehicleDetails();
        System.out.println("Load Capacity: " + loadCapacity + " tons");
        System.out.println("Truck Type: " + truckType);
    }
}

public class VehicleAndTransportSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of vehicles to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        VehicleAndTransportSystem[] vehicles = new VehicleAndTransportSystem[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Vehicle " + (i + 1) + ":");
            System.out.print("Vehicle ID: ");
            String vehicleId = scanner.nextLine();
            System.out.print("Make: ");
            String make = scanner.nextLine();
            System.out.print("Model: ");
            String model = scanner.nextLine();
            System.out.print("Year: ");
            int year = scanner.nextInt();
            System.out.print("Price: ");
            double price = scanner.nextDouble();
            System.out.print("Vehicle Type (1=Car, 2=Bike, 3=Truck): ");
            int type = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (type == 1) {
                System.out.print("Fuel Type: ");
                String fuelType = scanner.nextLine();
                System.out.print("Number of Doors: ");
                int doors = scanner.nextInt();
                scanner.nextLine();
                vehicles[i] = new Car(vehicleId, make, model, year, price, fuelType, doors);
            } else if (type == 2) {
                System.out.print("Bike Type: ");
                String bikeType = scanner.nextLine();
                System.out.print("Has Helmet (true/false): ");
                boolean hasHelmet = scanner.nextBoolean();
                scanner.nextLine();
                vehicles[i] = new Bike(vehicleId, make, model, year, price, bikeType, hasHelmet);
            } else if (type == 3) {
                System.out.print("Load Capacity (tons): ");
                double loadCapacity = scanner.nextDouble();
                System.out.print("Truck Type: ");
                String truckType = scanner.nextLine();
                vehicles[i] = new Truck(vehicleId, make, model, year, price, loadCapacity, truckType);
            } else {
                System.out.println("Invalid type, creating generic vehicle.");
                vehicles[i] = new VehicleAndTransportSystem(vehicleId, make, model, year, price);
            }
        }

        System.out.println("\n========== VEHICLE MANAGEMENT SYSTEM REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nVehicle " + (i + 1) + ":");
            vehicles[i].displayVehicleDetails();
            vehicles[i].startEngine();
            System.out.println();
        }

        scanner.close();
    }
}
