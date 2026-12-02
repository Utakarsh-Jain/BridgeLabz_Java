/*Problem 4 - GCR Java Arrays Level 2
Rework the program 2, especially the Hint f where if index equals maxDigit, we break from the loop. Here we want to modify to Increase the size of the array i,e maxDigit by 10 if the index is equal to maxDigit. This is done to consider all digits to find the largest and second-largest number 
Hint => 
In Hint f inside the loop if the index is equal to maxDigit, increase maxDigit and make digits array to store more elements. 
To do this, we need to create a new temp array of size maxDigit, copy from the current digits array the digits into the temp array, and assign the current digits array to the temp array
Now the digits array will be able to store all digits of the number in the array and then find the largest and second largest number


* Author : <Utakarsh Jain>
* Date : 22-09-2026
*/
import java.util.Scanner;
public class DynamicLargestSecondLargest {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        if (number < 0) {
            System.out.println("Invalid number.");
            return;
        }
        int maxDigit = 10;
        int digits[] = new int[maxDigit];
        int index = 0;
        while (number != 0) { // Extract digits one by one from the least significant end
            if (index == maxDigit) { // Grow the array by 10 when it becomes full
                maxDigit += 10;
                int[] temp = new int[maxDigit];
                for (int i = 0; i < digits.length; i++) { // Copy existing digits into the larger array
                    temp[i] = digits[i];
                }
                digits = temp;
            }
            digits[index] = number % 10;
            number /= 10;
            index++;
        }
        int largest = 0;
        int secondLargest = 0;
        // Find largest and second largest
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) { // Track the runner-up, ignoring duplicates of the largest
                secondLargest = digits[i];
            }
        }
        System.out.println("Largest digit = " + largest);
        System.out.println("Second largest digit = " + secondLargest);
        sc.close();
    }
}
