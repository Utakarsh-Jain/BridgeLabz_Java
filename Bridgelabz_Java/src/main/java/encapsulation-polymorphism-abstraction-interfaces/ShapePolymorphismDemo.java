
/*
 * Problem: Shape Polymorphism Demo
 * Industry: Geometry / Graphics
 * Concepts: Abstract Class, Abstract Method, Inheritance, Polymorphism, Encapsulation
 * Scenario: A graphics application manages different geometric shapes (Circle, Rectangle, Triangle).
 * Each shape calculates area and perimeter differently. Use abstraction to define common shape
 * behavior and polymorphism to calculate area/perimeter dynamically at runtime.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.encapsulationpolymorphismabstractioninterfaces;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Abstract class defining common shape behavior
abstract class Shape {
    // Encapsulated field - color is private to protect data
    private String color;

    public Shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // Abstract methods - each shape calculates area and perimeter differently
    public abstract double calculateArea();
    public abstract double calculatePerimeter();

    // Concrete method - common behavior for all shapes
    public void displayShapeInfo() {
        System.out.println("Color: " + color);
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());
    }
}

// Circle class - concrete implementation of abstract Shape class
class Circle extends Shape {
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    // Polymorphic implementation - circle area = π * r²
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    // Polymorphic implementation - circle perimeter = 2 * π * r
    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }
}

// Rectangle class - concrete implementation of abstract Shape class
class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    // Polymorphic implementation - rectangle area = length * width
    @Override
    public double calculateArea() {
        return length * width;
    }

    // Polymorphic implementation - rectangle perimeter = 2 * (length + width)
    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }
}

// Triangle class - concrete implementation of abstract Shape class
class Triangle extends Shape {
    private double side1;
    private double side2;
    private double side3;

    public Triangle(String color, double side1, double side2, double side3) {
        super(color);
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    // Polymorphic implementation - triangle area using Heron's formula
    @Override
    public double calculateArea() {
        double s = (side1 + side2 + side3) / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    // Polymorphic implementation - triangle perimeter = sum of all sides
    @Override
    public double calculatePerimeter() {
        return side1 + side2 + side3;
    }
}

public class ShapePolymorphismDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Shape> shapes = new ArrayList<>();

        System.out.print("Enter number of shapes to add: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Shape " + (i + 1) + ":");
            System.out.print("Shape Type (1=Circle, 2=Rectangle, 3=Triangle): ");
            int type = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            System.out.print("Color: ");
            String color = scanner.nextLine();

            switch (type) {
                case 1:
                    System.out.print("Radius: ");
                    double radius = scanner.nextDouble();
                    scanner.nextLine();
                    shapes.add(new Circle(color, radius));
                    break;
                case 2:
                    System.out.print("Length: ");
                    double length = scanner.nextDouble();
                    System.out.print("Width: ");
                    double width = scanner.nextDouble();
                    scanner.nextLine();
                    shapes.add(new Rectangle(color, length, width));
                    break;
                case 3:
                    System.out.print("Side 1: ");
                    double side1 = scanner.nextDouble();
                    System.out.print("Side 2: ");
                    double side2 = scanner.nextDouble();
                    System.out.print("Side 3: ");
                    double side3 = scanner.nextDouble();
                    scanner.nextLine();
                    shapes.add(new Triangle(color, side1, side2, side3));
                    break;
                default:
                    System.out.println("Invalid type, skipping shape.");
                    i--;
                    break;
            }
        }

        System.out.println("\n========== SHAPE POLYMORPHISM REPORT ==========");
        for (Shape shape : shapes) {
            shape.displayShapeInfo();
            System.out.println("----------------------------------------");
        }

        scanner.close();
    }
}
