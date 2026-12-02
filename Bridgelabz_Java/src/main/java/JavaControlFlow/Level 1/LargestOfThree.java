import java.util.Scanner;
/* 
Problem 3- GCR Control Flow Level 1
Write a program to check if the first, second, or third number is the largest of the three.
I/P => number1, number2, number3
O/P => 
Is the first number the largest? ____
Is the second number the largest? ___
Is the third number the largest? ___
Author : <Utakarsh Jain>
* Date : 21-09-2026
*/

class LargestOfThree {
    // Checks whether the first, second, or third number is the largest.
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number1:");
        int number1 = sc.nextInt();
        System.out.print("Enter number2:");
        int number2 = sc.nextInt();
        System.out.print("Enter number3:");
        int number3 = sc.nextInt();
        // A number is the largest when it is at least as large as both of the others.
        boolean firstLargest = number1 >= number2 && number1 >= number3;
        boolean secondLargest = number2 >= number1 && number2 >= number3;
        boolean thirdLargest = number3 >= number1 && number3 >= number2;
        System.out.println("Is the first number the largest? " + firstLargest);
        System.out.println("Is the second number the largest? " + secondLargest);
        System.out.println("Is the third number the largest? " + thirdLargest);
        sc.close();
    }
}