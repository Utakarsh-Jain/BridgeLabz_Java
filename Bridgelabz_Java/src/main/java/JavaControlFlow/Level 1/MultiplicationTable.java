import java.util.Scanner;
/*
Problem 18 - GCR Control Flow Level 1
Create a program to find the multiplication table of a number entered by the user from 6 to 9.
Hint => 
Take integer input and store it in the variable number
Using a for loop, find the multiplication table of number from 6 to 9 and print it in the format number * i = ___ 
* Author : <Utakarsh Jain>
* Date : 21-09-2026
*/
class MultiplicationTable {
    // Prints the multiplication table of the input for 6 through 9.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        // Generate only the 6 to 9 multiples requested by the problem.
        for (int i = 6; i <= 9; i++) {
            int result = number * i;
            System.out.println(number + " * " + i + " = " + result);
        }
        sc.close();
    }
}