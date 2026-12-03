/*
 * Problem: Pet Care Management - Assisted Problems
 * Industry: Pet Care / Veterinary
 * Concepts: Inheritance, Polymorphism, Method Overriding
 * Scenario: Create a Pet class as parent and derive Dog, Cat, and Bird classes.
 * Each pet type has different feeding and care requirements.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.inheritance.AssistedProblems;

import java.util.Scanner;

class Pet {
    protected String petId;
    protected String petName;
    protected String species;
    protected int age;
    protected double weight;

    public Pet(String petId, String petName, String species, int age, double weight) {
        this.petId = petId;
        this.petName = petName;
        this.species = species;
        this.age = age;
        this.weight = weight;
    }

    public void feedPet() {
        System.out.println("Feeding " + petName + " (" + species + ")");
    }

    public void displayPetDetails() {
        System.out.println("Pet ID: " + petId);
        System.out.println("Name: " + petName);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age);
        System.out.println("Weight: " + weight + " kg");
    }
}

class DogPet extends Pet {
    private String breed;
    private int walkMinutesPerDay;

    public DogPet(String petId, String petName, String species, int age, double weight, String breed, int walkMinutesPerDay) {
        super(petId, petName, species, age, weight);
        this.breed = breed;
        this.walkMinutesPerDay = walkMinutesPerDay;
    }

    @Override
    public void feedPet() {
        System.out.println("Feeding dog " + petName + " (" + breed + ") - Dog food and water");
    }

    @Override
    public void displayPetDetails() {
        super.displayPetDetails();
        System.out.println("Breed: " + breed);
        System.out.println("Walk Minutes Per Day: " + walkMinutesPerDay);
    }
}

class CatPet extends Pet {
    private boolean isIndoor;
    private String litterBoxType;

    public CatPet(String petId, String petName, String species, int age, double weight, boolean isIndoor, String litterBoxType) {
        super(petId, petName, species, age, weight);
        this.isIndoor = isIndoor;
        this.litterBoxType = litterBoxType;
    }

    @Override
    public void feedPet() {
        System.out.println("Feeding cat " + petName + " (" + breedName + ") - Cat food and water");
    }

    @Override
    public void displayPetDetails() {
        super.displayPetDetails();
        System.out.println("Indoor: " + isIndoor);
        System.out.println("Litter Box Type: " + litterBoxType);
    }

    private String breedName = "Domestic Shorthair";
}

class BirdPet extends Pet {
    private String speciesName;
    private boolean canFly;

    public BirdPet(String petId, String petName, String species, int age, double weight, String speciesName, boolean canFly) {
        super(petId, petName, species, age, weight);
        this.speciesName = speciesName;
        this.canFly = canFly;
    }

    @Override
    public void feedPet() {
        System.out.println("Feeding bird " + petName + " (" + speciesName + ") - Bird seed and water");
    }

    @Override
    public void displayPetDetails() {
        super.displayPetDetails();
        System.out.println("Species: " + speciesName);
        System.out.println("Can Fly: " + canFly);
    }
}

public class PetCareManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of pets to add: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        Pet[] pets = new Pet[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Pet " + (i + 1) + ":");
            System.out.print("Pet ID: ");
            String petId = scanner.nextLine();
            System.out.print("Pet Name: ");
            String petName = scanner.nextLine();
            System.out.print("Species: ");
            String species = scanner.nextLine();
            System.out.print("Age: ");
            int age = scanner.nextInt();
            System.out.print("Weight: ");
            double weight = scanner.nextDouble();
            System.out.print("Pet Type (1=Dog, 2=Cat, 3=Bird): ");
            int type = scanner.nextInt();
            scanner.nextLine();

            if (type == 1) {
                System.out.print("Breed: ");
                String breed = scanner.nextLine();
                System.out.print("Walk Minutes Per Day: ");
                int walkMinutesPerDay = scanner.nextInt();
                scanner.nextLine();
                pets[i] = new DogPet(petId, petName, species, age, weight, breed, walkMinutesPerDay);
            } else if (type == 2) {
                System.out.print("Indoor (true/false): ");
                boolean isIndoor = scanner.nextBoolean();
                System.out.print("Litter Box Type: ");
                String litterBoxType = scanner.nextLine();
                scanner.nextLine();
                pets[i] = new CatPet(petId, petName, species, age, weight, isIndoor, litterBoxType);
            } else if (type == 3) {
                System.out.print("Species Name: ");
                String speciesName = scanner.nextLine();
                System.out.print("Can Fly (true/false): ");
                boolean canFly = scanner.nextBoolean();
                scanner.nextLine();
                pets[i] = new BirdPet(petId, petName, species, age, weight, speciesName, canFly);
            } else {
                pets[i] = new Pet(petId, petName, species, age, weight);
            }
        }

        System.out.println("\n========== PET CARE MANAGEMENT REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nPet " + (i + 1) + ":");
            pets[i].displayPetDetails();
            pets[i].feedPet();
        }

        scanner.close();
    }
}
