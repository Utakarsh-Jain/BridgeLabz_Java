/*
 * Problem: Animal Shelter Management - Assisted Problems
 * Industry: Animal Care / Shelter
 * Concepts: Inheritance, Polymorphism, Method Overriding
 * Scenario: Create an Animal class as parent and derive specific animal types (Cat, Dog, Bird).
 * Each animal type has different feeding and care requirements.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.inheritance.AssistedProblems;

import java.util.Scanner;

class AnimalShelter {
    protected String animalId;
    protected String animalName;
    protected String species;
    protected int age;
    protected String healthStatus;

    public AnimalShelter(String animalId, String animalName, String species, int age, String healthStatus) {
        this.animalId = animalId;
        this.animalName = animalName;
        this.species = species;
        this.age = age;
        this.healthStatus = healthStatus;
    }

    public void careForAnimal() {
        System.out.println("Caring for " + animalName + " (" + species + ")");
    }

    public void displayAnimalDetails() {
        System.out.println("Animal ID: " + animalId);
        System.out.println("Name: " + animalName);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age);
        System.out.println("Health Status: " + healthStatus);
    }
}

class Cat extends AnimalShelter {
    private boolean isIndoor;
    private String favoriteFood;

    public Cat(String animalId, String animalName, String species, int age, String healthStatus, boolean isIndoor, String favoriteFood) {
        super(animalId, animalName, species, age, healthStatus);
        this.isIndoor = isIndoor;
        this.favoriteFood = favoriteFood;
    }

    @Override
    public void careForAnimal() {
        System.out.println("Caring for cat " + animalName + ": Provide litter box and " + favoriteFood);
    }

    @Override
    public void displayAnimalDetails() {
        super.displayAnimalDetails();
        System.out.println("Indoor: " + isIndoor);
        System.out.println("Favorite Food: " + favoriteFood);
    }
}

class Dog extends AnimalShelter {
    private String breed;
    private int dailyWalkMinutes;

    public Dog(String animalId, String animalName, String species, int age, String healthStatus, String breed, int dailyWalkMinutes) {
        super(animalId, animalName, species, age, healthStatus);
        this.breed = breed;
        this.dailyWalkMinutes = dailyWalkMinutes;
    }

    @Override
    public void careForAnimal() {
        System.out.println("Caring for dog " + animalName + ": Walk for " + dailyWalkMinutes + " minutes daily");
    }

    @Override
    public void displayAnimalDetails() {
        super.displayAnimalDetails();
        System.out.println("Breed: " + breed);
        System.out.println("Daily Walk Minutes: " + dailyWalkMinutes);
    }
}

class Bird extends AnimalShelter {
    private String wingSpan;
    private String favoriteSeed;

    public Bird(String animalId, String animalName, String species, int age, String healthStatus, String wingSpan, String favoriteSeed) {
        super(animalId, animalName, species, age, healthStatus);
        this.wingSpan = wingSpan;
        this.favoriteSeed = favoriteSeed;
    }

    @Override
    public void careForAnimal() {
        System.out.println("Caring for bird " + animalName + ": Provide " + favoriteSeed + " and flying space");
    }

    @Override
    public void displayAnimalDetails() {
        super.displayAnimalDetails();
        System.out.println("Wing Span: " + wingSpan);
        System.out.println("Favorite Seed: " + favoriteSeed);
    }
}

public class AnimalShelterManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of animals to add: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        AnimalShelter[] animals = new AnimalShelter[n];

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
            System.out.print("Health Status: ");
            String healthStatus = scanner.nextLine();
            System.out.print("Animal Type (1=Cat, 2=Dog, 3=Bird): ");
            int type = scanner.nextInt();
            scanner.nextLine();

            if (type == 1) {
                System.out.print("Indoor (true/false): ");
                boolean isIndoor = scanner.nextBoolean();
                System.out.print("Favorite Food: ");
                String favoriteFood = scanner.nextLine();
                scanner.nextLine();
                animals[i] = new Cat(animalId, animalName, species, age, healthStatus, isIndoor, favoriteFood);
            } else if (type == 2) {
                System.out.print("Breed: ");
                String breed = scanner.nextLine();
                System.out.print("Daily Walk Minutes: ");
                int dailyWalkMinutes = scanner.nextInt();
                scanner.nextLine();
                animals[i] = new Dog(animalId, animalName, species, age, healthStatus, breed, dailyWalkMinutes);
            } else if (type == 3) {
                System.out.print("Wing Span: ");
                String wingSpan = scanner.nextLine();
                System.out.print("Favorite Seed: ");
                String favoriteSeed = scanner.nextLine();
                scanner.nextLine();
                animals[i] = new Bird(animalId, animalName, species, age, healthStatus, wingSpan, favoriteSeed);
            } else {
                animals[i] = new AnimalShelter(animalId, animalName, species, age, healthStatus);
            }
        }

        System.out.println("\n========== ANIMAL SHELTER MANAGEMENT REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nAnimal " + (i + 1) + ":");
            animals[i].displayAnimalDetails();
            animals[i].careForAnimal();
        }

        scanner.close();
    }
}
