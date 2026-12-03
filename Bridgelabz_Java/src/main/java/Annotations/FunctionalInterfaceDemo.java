package main.java.Annotations;
/*
 * Functional Interface Annotation Demo
 * Problem Statement:
 * Demonstrate @FunctionalInterface to enforce at compile time that an interface
 * contains exactly one abstract method, allowing it to be used with lambdas.
 *
 * Approach:
 * 1. Declare interface Calculator annotated with @FunctionalInterface.
 * 2. Provide a single abstract method operate(int a, int b).
 * 3. Implement addition, subtraction, and multiplication using lambda expressions.
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

// Compiler verifies Calculator has exactly one abstract method
@FunctionalInterface
interface Calculator {
    int operate(int a, int b);
}

public class FunctionalInterfaceDemo {

    public static void main(String[] args) {
        // Lambda implementations for the single abstract method
        Calculator add = (a, b) -> a + b;
        Calculator subtract = (a, b) -> a - b;
        Calculator multiply = (a, b) -> a * b;

        System.out.println("Add: " + add.operate(10, 5));
        System.out.println("Subtract: " + subtract.operate(10, 5));
        System.out.println("Multiply: " + multiply.operate(10, 5));
    }
}
