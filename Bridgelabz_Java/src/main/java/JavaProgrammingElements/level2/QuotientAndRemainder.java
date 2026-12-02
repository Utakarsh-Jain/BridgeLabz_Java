/*
Quotient and Remainder - Division and Modulus
Reads two integers and prints their quotient and remainder.
Approach: Use integer division for the quotient and modulus for the remainder.
*/
import java.util.Scanner;
class QuotientAndRemainder {
    // Entry point: read two integers and print quotient and remainder
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int number1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int number2 = sc.nextInt();
        // Integer division gives the quotient; modulus gives the remainder
        int quotient = number1 / number2;
        int remainder = number1 % number2;
        System.out.println("The Quotient is " + quotient + " and Remainder is " + remainder + " of two numbers " + number1 + " and " + number2);
        sc.close();
    }
}