/*
 * Problem: Wildlife Sanctuary Management - Assisted Problems
 * Industry: Wildlife Conservation
 * Concepts: Inheritance, Polymorphism, Method Overriding
 * Scenario: Create an Animal class as parent and derive specific animal types (Lion, Tiger, Bear).
 * Each animal type has different feeding and care requirements.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.inheritance.AssistedProblems;

import java.util.Scanner;

class WildlifeAnimal {
    protected String animalId;
    protected String animalName;
    protected String species;
    protected int age;
    protected String habitat;

    public WildlifeAnimal(String animalId, String animalName, String species, int age, String habitat) {
        this.animalId = animalId;
        this.animalName = animalName;
        this.species = species;
        this.age = age;
        this.habitat = habitat;
    }

    public void careForAnimal() {
        System.out.println("Caring for " + animalName + " (" + species + ") in " + habitat + " habitat");
    }

    public void displayAnimalDetails() {
        System.out.println("Animal ID: " + animalId);
        System.out.println("Name: " + animalName);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age);
        System.out.println("Habitat: " + habitat);
    }
}

class Lion extends WildlifeAnimal {
    private String maneColor;
    private boolean isAlpha;

    public WildlifeAnimal(String animalId, String animalName, String species, int age, String habitat, String maneColor, boolean isAlpha) {
        super(animalId, animalName, species, age, habitat);
        this.maneColor = maneColor;
        this.isAlpha = isAlpha;
    }

    @Override
    public void careForAnimal() {
        System.out.println("Caring for lion " + animalName + " (" + breed + ") - Raw meat and large enclosure");
    }

    @Override
    public void displayAnimalDetails() {
        super.displayAnimalDetails();
        System.out.println("Mane Color: " + maneColor);
        System.out.println("Is Alpha: " + isAlpha);
    }

    private String breed = "African Lion";
}

class Tiger extends WildlifeAnimal {
    private String stripePattern;
    private boolean isEndangered;

    public Tiger(String animalId, String animalName, String species, int age, String habitat, String stripePattern, boolean isEndangered) {
        super(animalId, animalName, species, age, habitat);
        this.stripePattern = stripePattern;
        this.isEndangered = isEndangered;
    }

    @Override
    public void careForAnimal() {
        System.out.println("Caring for tiger " + animalName + " (" + stripePattern + " stripes) - Raw meat and large territory");
    }

    @Override
    public void displayAnimalDetails() {
        super.displayAnimalDetails();
        System.out.println("Stripe Pattern: " + stripePattern);
        System.out.println("Is Endangered: " + isEndangered);
    }
}

class Bear extends WildlifeAnimal {
    private String speciesType;
    private boolean hibernates;

    public Bear(String animalId, String animalName, String species, int age, String habitat, String speciesType, boolean hibernates) {
        super(animalId, animalName, species, age, habitat);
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

public class WildlifeSanctuaryManagement {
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
            System.out.print("Habitat: ");
            String habitat = scanner.nextLine();
            System.out.print("Animal Type (1=Lion, 2=Tiger, 3=Bear): ");
            int type = scanner.nextInt();
            scanner.nextLine();

            if (type == 1) {
                System.out.print("Mane Color: ");
                String maneColor = scanner.nextLine();
                System.out.print("Is Alpha (true/false): ");
                boolean isAlpha = scanner.nextBoolean();
                scanner.nextLine();
                animals[i] = new Lion(animalId, animalName, species, age, habitat, maneColor, isAlpha);
            } else if (type == 2) {
                System.out.print("Stripe Pattern: ");
                String stripePattern = scanner.nextLine();
                System.out.print("Is Endangered (true/false): ");
                boolean isEndangered = scanner.nextBoolean();
                scanner.nextLine();
                animals[i] = new Tiger(animalId, animalName, species, age, habitat, stripePattern, isEndangered);
            } else if (type == 3) {
                System.out.print("Species Type: ");
                String speciesType = scanner.nextLine();
                System.out.print("Hibernates (true/false): ");
                boolean hibernates = scanner.nextBoolean();
                scanner.nextLine();
                animals[i] = new Bear(animalId, animalName, species, age, habitat, speciesType, hibernates);
            } else {
                animals[i] = new WildlifeAnimal(animalId, animalName, species, age, habitat);
            }
        }

        System.out.println("\n========== WILDLIFE SANCTUARY MANAGEMENT REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nAnimal " + (i + 1) + ":");
            animals[i].displayAnimalDetails();
            animals[i].careForAnimal();
        }

        scanner.close();
    }
}
