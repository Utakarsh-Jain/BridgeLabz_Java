/*
 * Problem: Pet Shop Management - Assisted Problems
 * Industry: Pet Store / Retail
 * Concepts: Inheritance, Polymorphism, Method Overriding
 * Scenario: Create a Pet class as parent and derive specific pet types (Dog, Cat, Bird, Fish).
 * Each pet type has different care requirements and feeding habits.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.inheritance.AssistedProblems;

import java.util.Scanner;

class PetShop {
    protected String petId;
    protected String petName;
    protected String species;
    protected int age;
    protected double price;

    public PetShop(String petId, String petName, String species, int age, double price) {
        this.petId = petId;
        this.petName = petName;
        this.species = species;
        this.age = age;
        this.price = price;
    }

    public void careForPet() {
        System.out.println("Caring for " + petName + " (" + species + ")");
    }

    public void displayPetDetails() {
        System.out.println("Pet ID: " + petId);
        System.out.println("Name: " + petName);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age);
        System.out.println("Price: $" + price);
    }
}

class DogPetShop extends PetShop {
    private String breed;
    private int dailyWalkMinutes;

    public DogPetShop(String petId, String petName, String species, int age, double price, String breed, int dailyWalkMinutes) {
        super(petId, petName, species, age, price);
        this.breed = breed;
        this.dailyWalkMinutes = dailyWalkMinutes;
    }

    @Override
    public void careForPet() {
        System.out.println("Caring for dog " + petName + " (" + breed + ") - Walk for " + dailyWalkMinutes + " minutes daily");
    }

    @Override
    public void displayPetDetails() {
        super.displayPetDetails();
        System.out.println("Breed: " + breed);
        System.out.println("Daily Walk Minutes: " + dailyWalkMinutes);
    }
}

class CatPetShop extends PetShop {
    private boolean isIndoor;
    private String favoriteFood;

    public CatPetShop(String petId, String petName, String species, int age, double price, boolean isIndoor, String favoriteFood) {
        super(petId, petName, species, age, price);
        this.isIndoor = isIndoor;
        this.favoriteFood = favoriteFood;
    }

    @Override
    public void careForPet() {
        System.out.println("Caring for cat " + petName + " (" + breedName + ") - " + favoriteFood + " and litter box");
    }

    @Override
    public void displayPetDetails() {
        super.displayPetDetails();
        System.out.println("Indoor: " + isIndoor);
        System.out.println("Favorite Food: " + favoriteFood);
    }

    private String breedName = "Domestic Shorthair";
}

class BirdPetShop extends PetShop {
    private String speciesName;
    private boolean canFly;

    public BirdPetShop(String petId, String petName, String species, int age, double price, String speciesName, boolean canFly) {
        super(petId, petName, species, age, price);
        this.speciesName = speciesName;
        this.canFly = canFly;
    }

    @Override
    public void careForPet() {
        System.out.println("Caring for bird " + petName + " (" + speciesName + ") - Bird seed and flying space");
    }

    @Override
    public void displayPetDetails() {
        super.displayPetDetails();
        System.out.println("Species: " + speciesName);
        System.out.println("Can Fly: " + canFly);
    }
}

public class PetShopManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of pets to add: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        PetShop[] pets = new PetShop[n];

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
            System.out.print("Price: ");
            double price = scanner.nextDouble();
            System.out.print("Pet Type (1=Dog, 2=Cat, 3=Bird): ");
            int type = scanner.nextInt();
            scanner.nextLine();

            if (type == 1) {
                System.out.print("Breed: ");
                String breed = scanner.nextLine();
                System.out.print("Walk Minutes Per Day: ");
                int walkMinutesPerDay = scanner.nextInt();
                scanner.nextLine();
                pets[i] = new DogPetShop(petId, petName, species, age, price, breed, walkMinutesPerDay);
            } else if (type == 2) {
                System.out.print("Indoor (true/false): ");
                boolean isIndoor = scanner.nextBoolean();
                System.out.print("Favorite Food: ");
                String favoriteFood = scanner.nextLine();
                scanner.nextLine();
                pets[i] = new CatPetShop(petId, petName, species, age, price, isIndoor, favoriteFood);
            } else if (type == 3) {
                System.out.print("Species Name: ");
                String speciesName = scanner.nextLine();
                System.out.print("Can Fly (true/false): ");
                boolean canFly = scanner.nextBoolean();
                scanner.nextLine();
                pets[i] = new BirdPetShop(petId, petName, species, age, price, speciesName, canFly);
            } else {
                pets[i] = new PetShop(petId, petName, species, age, price);
            }
        }

        System.out.println("\n========== PET SHOP MANAGEMENT REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nPet " + (i + 1) + ":");
            pets[i].displayPetDetails();
            pets[i].careForPet();
        }

        scanner.close();
    }
}
