package Java_AnnotationsAndThirdPartyLibrary;

/*

Functional Interface Annotation Demo
Problem Statement: Demonstrate @FunctionalInterface to ensure an interface has exactly one abstract method.
Approach: Define a functional interface and use it with a lambda expression.

*/

@FunctionalInterface
interface Calculator {
    int operate(int a, int b);
}

public class FunctionalInterfaceDemo {

    public static void main(String[] args) {
        Calculator add = (a, b) -> a + b;
        Calculator subtract = (a, b) -> a - b;
        Calculator multiply = (a, b) -> a * b;

        System.out.println("Add: " + add.operate(10, 5));
        System.out.println("Subtract: " + subtract.operate(10, 5));
        System.out.println("Multiply: " + multiply.operate(10, 5));
    }
}
