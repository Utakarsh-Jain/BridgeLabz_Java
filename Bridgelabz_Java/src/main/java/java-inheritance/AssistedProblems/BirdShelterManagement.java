/*
 * Problem: Bird Sanctuary Management - Assisted Problems
 * Industry: Avian Care / Aviary
 * Concepts: Inheritance, Polymorphism, Method Overriding
 * Scenario: Create a Bird class as parent and derive specific bird types (Parrot, Eagle, Penguin).
 * Each bird type has different flying abilities and care requirements.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java.inheritance.AssistedProblems;

import java.util.Scanner;

// Parent class - BirdShelter
class BirdShelter {
    protected String birdId;
    protected String birdName;
    protected String species;
    protected int age;
    protected double weight;

    public BirdShelter(String birdId, String birdName, String species, int age, double weight) {
        this.birdId = birdId;
        this.birdName = birdName;
        this.species = species;
        this.age = age;
        this.weight = weight;
    }

    public void fly() {
        System.out.println(birdName + " (" + species + ") is flying");
    }

    public void displayBirdDetails() {
        System.out.println("Bird ID: " + birdId);
        System.out.println("Name: " + birdName);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age);
        System.out.println("Weight: " + weight + " kg");
    }
}

// Child class - Parrot extends BirdShelter
class Parrot extends BirdShelter {
    private String color;
    private boolean canTalk;

    public Parrot(String birdId, String birdName, String species, int age, double weight, String color, boolean canTalk) {
        super(birdId, birdName, species, age, weight);
        this.color = color;
        this.canTalk = canTalk;
    }

    @Override
    public void fly() {
        System.out.println(birdName + " the parrot is flying with colorful wings");
    }

    @Override
    public void displayBirdDetails() {
        super.displayBirdDetails();
        System.out.println("Color: " + color);
        System.out.println("Can Talk: " + canTalk);
    }
}

// Child class - Eagle extends BirdShelter
class Eagle extends BirdShelter {
    private double wingSpan;
    private boolean isPredator;

    public Eagle(String birdId, String birdName, String species, int age, double weight, String wingSpan, boolean isPredator) {
        super(birdId, birdName, species, age, weight);
        this.wingSpan = wingSpan;
        this.isPredator = isPredator;
    }

    @Override
    public void fly() {
        System.out.println(birdName + " the eagle is soaring high with " + wingSpan + " wingspan");
    }

    @Override
    public void displayBirdDetails() {
        super.displayBirdDetails();
        System.out.println("Wing Span: " + wingSpan);
        System.out.println("Is Predator: " + isPredator);
    }
}

// Child class - Penguin extends BirdShelter
class Penguin extends BirdShelter {
    private boolean canSwim;
    private String habitat;

    public Penguin(String birdId, String birdName, String species, int age, double weight, String wingSpan, boolean canSwim, String habitat) {
        super(birdId, birdName, species, age, weight);
        this.wingSpan = wingSpan;
        this.canSwim = canSwim;
        this.habitat = habitat;
    }

    @Override
    public void fly() {
        System.out.println(birdName + " the penguin cannot fly, but swims in water");
    }

    @Override
    public void displayBirdDetails() {
        super.displayBirdDetails();
        System.out.println("Wing Span: " + wingSpan);
        System.out.println("Can Swim: " + canSwim);
        System.out.println("Habitat: " + habitat);
    }
}

public class BirdShelterManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of birds to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        BirdShelter[] birds = new BirdShelter[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Bird " + (i + 1) + ":");
            System.out.print("Bird ID: ");
            String birdId = scanner.nextLine();
            System.out.print("Bird Name: ");
            String birdName = scanner.nextLine();
            System.out.print("Species: ");
            String species = scanner.nextLine();
            System.out.print("Age: ");
            int age = scanner.nextInt();
            System.out.print("Weight: ");
            double weight = scanner.nextDouble();
            System.out.print("Bird Type (1=Parrot, 2=Eagle, 3=Penguin): ");
            int type = scanner.nextInt();
            scanner.nextLine();

            if (type == 1) {
                System.out.print("Color: ");
                String color = scanner.nextLine();
                System.out.print("Can Talk (true/false): ");
                boolean canTalk = scanner.nextBoolean();
                scanner.nextLine();
                birds[i] = new Parrot(birdId, birdName, species, age, weight, color, canTalk);
            } else if (type == 2) {
                System.out.print("Wing Span: ");
                String wingSpan = scanner.nextLine();
                System.out.print("Is Predator (true/false): ");
                boolean isPredator = scanner.nextBoolean();
                scanner.nextLine();
                birds[i] = new Eagle(birdId, birdName, species, age, weight, wingSpan, isPredator);
            } else if (type == 3) {
                System.out.print("Can Swim (true/false): ");
                boolean canSwim = scanner.nextBoolean();
                System.out.print("Habitat: ");
                String habitat = scanner.nextLine();
                scanner.nextLine();
                birds[i] = new Penguin(birdId, birdName, species, age, weight, wingSpan, canSwim, habitat);
            } else {
                birds[i] = new BirdShelter(birdId, birdName, species, age, weight);
            }
        }

        System.out.println("\n========== BIRD SHELTER MANAGEMENT REPORT ==========");
        for (int i = 0; i < n; i++) {
            System.out.println("\nBird " + (i + 1) + ":");
            birds[i].displayBirdDetails();
            birds[i].fly();
        }

        scanner.close();
    }
}
