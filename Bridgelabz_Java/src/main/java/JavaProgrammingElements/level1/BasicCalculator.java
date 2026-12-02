/*
Basic Calculator - Arithmetic Operations
Reads two numbers and performs addition, subtraction, multiplication, and division.
Approach: Apply each arithmetic operator to the two inputs and print all results.
*/
import java.util.Scanner;
class BasicCalculator {
    // Entry point: read two numbers and print the four basic operations
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double number1 = sc.nextDouble();
        System.out.print("Enter second number: ");
        double number2 = sc.nextDouble();
        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;
        double division = number1 / number2;
        System.out.println("The addition, subtraction, multiplication and " + "division value of 2 numbers " + number1 + " and " + number2 + " is " + addition + ", "+ subtraction + ", " + multiplication + ", and " + division);
        sc.close();
    }
}