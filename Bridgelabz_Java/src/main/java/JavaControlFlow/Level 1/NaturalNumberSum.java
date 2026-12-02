import java.util.Scanner;
/* 
Problem 4- GCR Control Flow Level 1
Write a program to check for the natural number and write the sum of n natural numbers 
Hint => 
A Natural Number is a positive integer (1,2,3, etc) sometimes with the inclusion of 0
A sum of n natural numbers is n * (n+1) / 2 
I/P => number
O/P => If the number is a positive integer then the output is
The sum of ___ natural numbers is ___
Otherwise 
The number ___ is not a natural number

Author : <Utakarsh Jain>
* Date : 21-09-2026
*/
class NaturalNumberSum {
    // Computes the sum of the first n natural numbers using the formula n * (n + 1) / 2.
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int number = sc.nextInt();
        if (number > 0) {
            // Formula for the sum of the first n natural numbers.
            int sum = number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }
        sc.close();
    }
}
