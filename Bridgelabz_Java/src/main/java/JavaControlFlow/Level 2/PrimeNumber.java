import java.util.Scanner;
/**
Problem 4 - GCR Control Flow Level 2
Write a Program to check if the given number is a prime number or not
Hint => 
A number that can be divided exactly only by itself and 1 are Prime Numbers,
Prime Numbers checks are done for numbers greater than 1
Loop through all the numbers from 2 to the user input number and check if the reminder is zero. If the reminder is zero break out from the loop as the number is divisible by some other number and is not a prime number. 
Use isPrime boolean variable to store the result


Approach: Treat numbers less than or equal to 1 as non-prime, then test divisibility from 2 up to number - 1.
 * Author : <Utakarsh Jain>
* Date : 21-09-2026
*/
class PrimeNumber {
    // Reads an integer and reports whether it is prime.
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number = sc.nextInt();
        boolean isPrime = true;
        if (number <= 1) {
            isPrime = false;
        } else {
            // Any divisor between 2 and number - 1 means the number is not prime.
            for (int i = 2; i < number; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        if (isPrime) {
            System.out.println(number + " is a Prime Number.");
        } else {
            System.out.println(number + " is not a Prime Number.");
        }
        sc.close();
    }
}