/*
 * Problem: Animal Hierarchy - Assisted Problems
 * Industry: Zoology / Animal Kingdom
 * Concepts: Inheritance, Inherited Methods, Method Overriding
 * Scenario: Create an Animal class as parent and derive specific animal classes (Mammal, Bird, Reptile) to demonstrate inheritance.
 * Each animal type has specific characteristics and behaviors.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.inheritance.AssistedProblems;

import java.util.Scanner;

// Parent class - Animal
class Animal {
    // Protected fields - accessible to subclasses
    protected String animalId;
    protected String animalName;
    protected String species;
    protected int age;

    // Constructor
    public Animal(String animalId, String animalName, String species, int age) {
        this.animalId = animalId;
        this.animalName = animalName;
        this.species = species;
        this.age = age;
    }

    // Method to display animal details
    public void displayAnimalDetails() {
        System.out.println("Animal ID: " + animalId);
        System.out.println("Name: " + animalName);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age);
    }

    // Method to make sound
    public void makeSound() {
        System.out.println("Animal makes a sound");
    }

    // Method to move
    public void move() {
        System.out.println("Animal moves");
    }
}

// Child class - Mammal extends Animal
class Mammal extends Animal {
    private boolean hasFur;
    private String milkProduction;

    public Mammal(String animalId, String animalName, String species, int age, boolean hasFur, String milkProduction) {
        super(animalId, animalName, species, age);
        this.hasFur = hasFur;
        this.milkProduction = milkProduction;
    }

    @Override
    public void makeSound() {
        System.out.println("Mammal makes a sound");
    }

    @Override
    public void move() {
        System.out.println("Mammal walks on land");
    }

    public void displayMammalDetails() {
        displayAnimalDetails();
        System.out.println("Has Fur: " + hasFur);
        System.out.println("Milk Production: " + milkProduction);
    }
}

// Child class - Bird extends Animal
class Bird extends Animal {
    private boolean canFly;
    private String beakType;

    public Bird(String animalId, String animalName, String species, int age, boolean canFly, String beakType) {
        super(animalId, animalName, species, age);
        this.canFly = canFly;
        this.beakType = beakType;
    }

    @Override
    public void makeSound() {
        System.out.println("Bird chirps");
    }

    @Override
    public void move() {
        System.out.println("Bird flies in the sky");
    }

    public void displayBirdDetails() {
        displayAnimalDetails();
        System.out.println("Can Fly: " + canFly);
        System.out.println("Beak Type: " + beakType);
    }
}

// Child class - Reptile extends Animal
class Reptile extends Animal {
    private boolean hasScales;
    private boolean isColdBlooded;

    public Reptile(String animalId, String animalName, String species, int age, boolean hasScales, boolean isColdBlooded) {
        super(animalId, animalName, species, age);
        this.hasScales = hasScales;
        this.isColdBlooded = isColdBlooded;
    }

    @Override
    public void makeSound() {
        System.out.println("Reptile hisses");
    }

    @Override
    public void move() {
        System.out.println("Reptile crawls on ground");
    }

    public void displayReptileDetails() {
        displayAnimalDetails();
        System.out.println("Has Scales: " + hasScales);
        System.out.println("Cold Blooded: " + isColdBlooded);
    }
}

public class AnimalHiearchy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of animals to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Animal[] animals = new Animal[n];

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
            System.out.print("Animal Type (1=Mammal, 2=Bird, 3=Reptile): ");
            int type = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            if (type == 1) {
                System.out.print("Has Fur (true/false): ");
                boolean hasFur = scanner.nextBoolean();
                System.out.print("Milk Production: ");
                String milkProduction = scanner.nextLine();
                scanner.nextLine();
                animals[i] = new Mammal(animalId, animalName, species, age, hasFur, milkProduction);
            } else if (type == 2) {
                System.out.print("Can Fly (true/false): ");
                boolean canFly = scanner.nextBoolean();
                System.out.print("Beak Type: ");
                String beakType = scanner.nextLine();
                scanner.nextLine();
                animals[i] = new Bird(animalId, animalName, species, age, canFly, beakType);
            } else if (type == 3) {
                System.out.print("Has Scales (true/false): ");
                boolean hasScales = scanner.nextBoolean();
                System.out.print("Cold Blooded (true/false): ");
                boolean isColdBlooded = scanner.nextBoolean();
                scanner.nextLine();
                animals[i] = new Reptile(animalId, animalName, species, age, hasScales, isColdBlooded);
            } else {
                System.out.println("Invalid type, creating generic animal.");
                animals[i] = new Animal(animalId, animalName, species, age);
            }
        }

        System.out.println("\n========== ANIMAL HIERARCHY REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nAnimal " + (i + 1) + ":");
            animals[i].displayAnimalDetails();
            animals[i].makeSound();
            animals[i].move();
            System.out.println();
        }

        scanner.close();
    }
}
