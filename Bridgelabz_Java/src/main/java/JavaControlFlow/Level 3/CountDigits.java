import java.util.Scanner;
/*
Problem 2 - GCR Control Flow Level 3
Create a program to count the number of digits in an integer.
Hint => 
Get an integer input for the number variable.
Create an integer variable count with value 0.
Use a loop to iterate until number is not equal to 0.
Remove the last digit from number in each iteration
Increase count by 1 in each iteration.
Finally display the count to show the number of digits

Approach: Read an integer and count its digits by repeatedly removing the last digit with division by 10.
 * Author : <Utakarsh Jain>
* Date : 21-09-2026
*/
class CountDigits {
    // Reads an integer and prints the number of digits it contains.
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer:");
        int number = sc.nextInt();
        int count = 0;
        // Zero has one digit; otherwise count digits by removing them one at a time.
        if (number == 0) {
            count = 1;
        } else {
            while (number != 0) {
                number = number / 10;
                count++;
            }
        }
        System.out.println("Number of digits: " + count);
        sc.close();
    }
}
