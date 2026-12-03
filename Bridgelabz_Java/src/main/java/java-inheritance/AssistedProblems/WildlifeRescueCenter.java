/*
 * Problem: Wildlife Rescue Center - Assisted Problems
 * Industry: Wildlife Conservation / Rescue
 * Concepts: Inheritance, Polymorphism, Method Overriding
 * Scenario: Create an Animal class as parent and derive specific animal types (Bear, Wolf, Deer).
 * Each animal type has different care requirements and rehabilitation needs.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.inheritance.AssistedProblems;

import java.util.Scanner;

// Parent class - WildlifeAnimal
class WildlifeAnimal {
    protected String animalId;
    protected String animalName;
    protected String species;
    protected int age;
    protected String rescueReason;

    public WildlifeAnimal(String animalId, String animalName, String species, int age, String rescueReason) {
        this.animalId = animalId;
        this.animalName = animalName;
        this.species = species;
        this.age = age;
        this.rescueReason = rescueReason;
    }

    public void careForAnimal() {
        System.out.println("Caring for " + animalName + " (" + species + ") - " + rescueReason);
    }

    public void displayAnimalDetails() {
        System.out.println("Animal ID: " + animalId);
        System.out.println("Name: " + animalName);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age);
        System.out.println("Rescue Reason: " + rescueReason);
    }
}

// Child class - Bear extends WildlifeAnimal
class Bear extends WildlifeAnimal {
    private String speciesType;
    private boolean hibernates;

    public Bear(String animalId, String animalName, String species, int age, String rescueReason, String speciesType, boolean hibernates) {
        super(animalId, animalName, species, age, rescueReason);
        this.speciesType = speciesType;
        this.hibernates = hibernates;
    }

    @Override
    public void careForAnimal() {
        System.out.println("Caring for bear " + animalName + " (" + speciesType + ") - Fish, berries, and honey");
    }

    @Override
    public void displayAnimalDetails() {
        super.displayAnimalDetails();
        System.out.println("Species Type: " + speciesType);
        System.out.println("Hibernates: " + hibernates);
    }
}

// Child class - Wolf extends WildlifeAnimal
class Wolf extends WildlifeAnimal {
    private String packName;
    private boolean isAlpha;

    public Wolf(String animalId, String animalName, String species, int age, String rescueReason, String packName, boolean isAlpha) {
        super(animalId, animalName, species, age, rescueReason);
        this.packName = packName;
        this.isAlpha = isAlpha;
    }

    @Override
    public void careForAnimal() {
        System.out.println("Caring for wolf " + animalName + " (" + packName + " pack) - Raw meat and large territory");
    }

    @Override
    public void displayAnimalDetails() {
        super.displayAnimalDetails();
        System.out.println("Pack Name: " + packName);
        System.out.println("Is Alpha: " + isAlpha);
    }
}

// Child class - Deer extends WildlifeAnimal
class Deer extends WildlifeAnimal {
    private String antlerType;
    private boolean migrates;

    public Deer(String animalId, String animalName, String species, int age, String rescueReason, String antlerType, boolean migrates) {
        super(animalId, animalName, species, age, rescueReason);
        this.antlerType = antlerType;
        this.migrates = migrates;
    }

    @Override
    public void careForAnimal() {
        System.out.println("Caring for deer " + animalName + " (" + antlerType + " antlers) - Fresh grass and water");
    }

    @Override
    public void displayAnimalDetails() {
        super.displayAnimalDetails();
        System.out.println("Antler Type: " + antlerType);
        System.out.println("Migrates: " + migrates);
    }
}

public class WildlifeRescueCenter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of animals to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        WildlifeAnimal[] animals = new WildlifeAnimal[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Animal " + (i + 1) + ":");
            System.out.print("Animal ID: ");
            String animalId = scanner.nextLine();
            System.out.print("Animal Name: ");
            String animalName = scanner.nextLine();
            System.out.print("Species: ");
            String species = scanner.nextLine();
            System.out.print("Age: ");
            int age = scanner.nextInt();
            System.out.print("Rescue Reason: ");
            String rescueReason = scanner.nextLine();
            System.out.print("Animal Type (1=Bear, 2=Wolf, 3=Deer): ");
            int type = scanner.nextInt();
            scanner.nextLine();

            if (type == 1) {
                System.out.print("Species Type: ");
                String speciesType = scanner.nextLine();
                System.out.print("Hibernates (true/false): ");
                boolean hibernates = scanner.nextBoolean();
                scanner.nextLine();
                animals[i] = new Bear(animalId, animalName, species, age, rescueReason, speciesType, hibernates);
            } else if (type == 2) {
                System.out.print("Pack Name: ");
                String packName = scanner.nextLine();
                System.out.print("Is Alpha (true/false): ");
                boolean isAlpha = scanner.nextBoolean();
                scanner.nextLine();
                animals[i] = new Wolf(animalId, animalName, species, age, rescueReason, packName, isAlpha);
            } else if (type == 3) {
                System.out.print("Antler Type: ");
                String antlerType = scanner.nextLine();
                System.out.print("Migrates (true/false): ");
                boolean migrates = scanner.nextBoolean();
                scanner.nextLine();
                animals[i] = new Deer(animalId, animalName, species, age, rescueReason, antlerType, migrates);
            } else {
                animals[i] = new WildlifeAnimal(animalId, animalName, species, age, rescueReason);
            }
        }

        System.out.println("\n========== WILDLIFE RESCUE CENTER REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nAnimal " + (i + 1) + ":");
            animals[i].displayAnimalDetails();
            animals[i].careForAnimal();
        }

        scanner.close();
    }
}
