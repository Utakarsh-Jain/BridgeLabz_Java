import java.util.Scanner;
/*
Problem - Fibonacci Series
Create a program to print the Fibonacci series up to N terms.
Hint =>
The Fibonacci series is a sequence where each number is the sum of the two preceding ones, usually starting with 0 and 1.
Example: 0, 1, 1, 2, 3, 5, 8, 13, ...
Get an integer input for the number of terms.
Create three integer variables: first = 0, second = 1, and next.
Print the first two terms.
Run a for loop from i = 2 to i < number of terms.
Inside the loop, calculate next = first + second, print it, then update first = second and second = next.

Approach: Read the number of terms, then iteratively generate and print Fibonacci numbers.
 * Author : <Opencode>
 * Date : 03-12-2026
*/
class FibonacciSeries {
    // Reads the number of terms and prints the Fibonacci series up to that many terms.
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms:");
        int terms = sc.nextInt();
        int first = 0;
        int second = 1;
        // Print the first term if at least one term is requested.
        if (terms >= 1) {
            System.out.print(first + " ");
        }
        // Print the second term if at least two terms are requested.
        if (terms >= 2) {
            System.out.print(second + " ");
        }
        // Generate and print remaining terms using the Fibonacci recurrence.
        for (int i = 2; i < terms; i++) {
            int next = first + second;
            System.out.print(next + " ");
            first = second;
            second = next;
        }
        System.out.println(); // Move to the next line after printing the series.
        sc.close();
    }
}
