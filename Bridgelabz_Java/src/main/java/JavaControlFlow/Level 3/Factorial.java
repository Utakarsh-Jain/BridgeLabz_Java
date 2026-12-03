import java.util.Scanner;
/*
Problem - Factorial Calculation
Create a program to calculate the factorial of a given number.
Hint =>
The factorial of a non-negative integer n is the product of all positive integers less than or equal to n.
For example: 5! = 5 * 4 * 3 * 2 * 1 = 120
Get an integer input for the number variable.
Create an integer variable factorial with initial value 1.
Run a for loop from i = 1 to i <= number.
Inside the loop, multiply factorial by i.
After the loop, print the factorial value.
Handle the case where the number is negative by printing an error message.

Approach: Read a number, multiply all integers from 1 to that number, and print the result.
 * Author : <Opencode>
 * Date : 03-12-2026
*/
class Factorial {
    // Reads an integer and prints its factorial.
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number = sc.nextInt();
        // Factorial is not defined for negative numbers.
        if (number < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long factorial = 1;
            // Multiply all integers from 1 up to number.
            for (int i = 1; i <= number; i++) {
                factorial = factorial * i;
            }
            System.out.println("Factorial of " + number + " is: " + factorial);
        }
        sc.close();
    }
}
