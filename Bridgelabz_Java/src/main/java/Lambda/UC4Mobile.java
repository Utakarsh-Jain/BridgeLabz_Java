
/*
 * UC4Mobile - Mobile Number Validation using Lambda Expression
 * Validates mobile numbers in format: XX XXXXXXXXXX (2-digit country code + space + 10-digit number)
 * Uses a functional interface with lambda expression for validation logic.
 */

package main.java.Lambda;

/**
 * Functional interface for validating mobile numbers.
 * Defines a single abstract method validate() that takes a mobile number string
 * and returns true if valid, false otherwise.
 */
@FunctionalInterface
interface MobileValidator {
    boolean validate(String mobile);
}

public class UC4Mobile {
    public static void main(String[] args) {
        // Lambda expression implementing MobileValidator
        // Validates mobile number format: 2 digits, space, 10 digits (e.g., "91 9919819801")
        MobileValidator mobile =
                number -> number != null &&
                        number.matches("^[0-9]{2} [0-9]{10}$");

        // Test with valid mobile number (country code 91 + 10-digit number)
        System.out.println(mobile.validate("91 9919819801"));
        // Test with invalid mobile number (missing country code and space)
        System.out.println(mobile.validate("9919819801"));
    }
}
