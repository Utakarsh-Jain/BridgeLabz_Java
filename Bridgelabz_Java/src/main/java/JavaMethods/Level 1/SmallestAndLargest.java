/*
Problem 8 - GCR Array Method Level 1
Write a program to find the smallest and the largest of the 3 numbers.
Hint => 
Take user input for 3 numbers
Write a single method to find the smallest and largest of the three numbers
public static int[] findSmallestAndLargest(int number1, int number2, int number3)

Author : <Utakarsh Jain>
* Date : 23-09-2026
Approach: Compare the three numbers while tracking the smallest and largest, then return them as an array.
*/
import java.util.Scanner;
class SmallestAndLargest {
    // Returns the smallest and largest of the three numbers as an int array.
    public int[] findSmallestAndLargest(int number1, int number2, int number3) {
        int smallest = number1;
        int largest = number1;
        if (number2 < smallest) {
            smallest = number2;
        }
        if (number3 < smallest) {
            smallest = number3;
        }
        if (number2 > largest) {
            largest = number2;
        }
        if (number3 > largest) {
            largest = number3;
        }
        return new int[]{smallest, largest};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Reads three numbers and prints the smallest and largest.
        System.out.print("Enter number 1:");
        int number1 = sc.nextInt();
        System.out.print("Enter number 2:");
        int number2 = sc.nextInt();
        System.out.print("Enter number 3:");
        int number3 = sc.nextInt();
        SmallestAndLargest obj = new SmallestAndLargest();
        int[] result = obj.findSmallestAndLargest(number1, number2, number3);
        System.out.println("Smallest: " + result[0]);
        System.out.println("Largest: " + result[1]);
        sc.close();
    }
}