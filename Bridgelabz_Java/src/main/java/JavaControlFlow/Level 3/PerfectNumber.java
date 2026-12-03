import java.util.Scanner;
/*
Problem - Perfect Number Check
Create a program to check if a number is a Perfect Number.
Hint =>
A perfect number is a positive integer that is equal to the sum of its proper divisors, excluding itself.
For example, Divisors of 6: 1, 2, 3
Sum of divisors: 1 + 2 + 3 = 6
Get an integer input for the number variable.
Create an integer variable sum with initial value 0.
Run a for loop from i = 1 to i < number.
Inside the loop, check if number is divisible by i.
If true, add i to sum.
Outside the loop Check if sum is equal to number.
If the sum is equal to the number, print Perfect Number. Otherwise, print Not a Perfect Number.

Approach: Read a number, add all proper divisors, and check whether their sum equals the number.
 * Author : <Opencode>
 * Date : 03-12-2026
*/
class PerfectNumber {
    // Reads an integer and reports whether it is a Perfect Number.
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number = sc.nextInt();
        int sum = 0;
        // Add every proper divisor (divisors less than the number).
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                sum = sum + i;
            }
        }
        if (sum == number) {
            System.out.println(number + " is a Perfect Number.");
        } else {
            System.out.println(number + " is not a Perfect Number.");
        }
        sc.close();
    }
}
