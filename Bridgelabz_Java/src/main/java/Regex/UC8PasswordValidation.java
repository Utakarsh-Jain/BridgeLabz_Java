
/*
 * UC8PasswordValidation - Password Validation using Regular Expressions
 * Validates password strength based on multiple criteria:
 * - At least one uppercase letter
 * - At least one digit
 * - At least one special character
 * - Minimum 8 characters total
 * Input is taken from the user.
 */

package main.java.Regex;

import java.util.regex.Pattern;
import java.util.Scanner;

public class UC8PasswordValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Prompt user to enter a password
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        // Regular expression for password validation:
        // (?=.*[A-Z])     - At least one uppercase letter
        // (?=.*[0-9])     - At least one digit
        // (?=.{8,}$)      - Minimum 8 characters
        // [A-Za-z0-9]*[^A-Za-z0-9] - At least one special character
        // [A-Za-z0-9]*    - Remaining characters can be alphanumeric
        String regex =
                "^(?=.*[A-Z])(?=.*[0-9])(?=.{8,}$)"
                + "[A-Za-z0-9]*[^A-Za-z0-9]"
                + "[A-Za-z0-9]*$";

        // Check if password matches the regex pattern
        System.out.println(Pattern.matches(regex, password)
                ? "Valid Password" : "Invalid Password");

        sc.close(); // Release scanner resources
    }
}
