import java.util.Scanner;
/*
Problem - Prime Number Check
Create a program to check if a number is Prime or not.
Hint =>
A prime number is a number greater than 1 that has only two factors: 1 and itself.
Get an integer input and store it in the number variable.
Create a boolean variable isPrime and initialize it to true.
Run a for loop from i = 2 to i <= number / 2.
Inside the loop, check if number is divisible by i.
If true, set isPrime to false and break the loop.
After the loop, check if isPrime is true and number is greater than 1.
If both conditions are true, print Prime Number. Otherwise, print Not a Prime Number.

Approach: Read a number, check divisibility from 2 to number/2, and determine primality.
 * Author : <Opencode>
 * Date : 03-12-2026
*/
class PrimeNumber {
    // Reads an integer and reports whether it is a Prime Number.
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number = sc.nextInt();
        boolean isPrime = true;
        // A prime number must be greater than 1.
        if (number <= 1) {
            isPrime = false;
        } else {
            // Check divisibility from 2 up to number/2.
            for (int i = 2; i <= number / 2; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break; // No need to check further once a divisor is found.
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
