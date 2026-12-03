
/*
 * Find Second Largest Element in a List
 * Given a list of integers, find the second largest element without using sorting.
 * Input is taken from the user.
 *
 * Concepts: ArrayList, List, Scanner
 */

package main.java.Collections.ListInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SecondLargestElement {

    /**
     * Method to find the second largest element in a list without sorting.
     * Tracks the largest and second largest elements in a single pass.
     *
     * @param list - List of integers to find second largest from
     * @return The second largest integer, or -1 if list has fewer than 2 elements
     */
    public static int findSecondLargest(List<Integer> list) {
        // Validate: list must have at least 2 elements to have a second largest
        if (list == null || list.size() < 2) {
            return -1;
        }
        // Initialize trackers for largest and second largest values
        int first = Integer.MIN_VALUE;   // Track largest element found
        int second = Integer.MIN_VALUE;  // Track second largest element found

        // Iterate through each element in the list
        for (int num : list) {
            // If current number is larger than largest, shift largest to second and update largest
            if (num > first) {
                second = first; // Previous largest becomes second largest
                first = num;    // Current number becomes new largest
            }
            // If current number is between first and second, update second only
            else if (num > second && num != first) {
                second = num; // Update second largest
            }
        }

        // Return second largest, or -1 if no valid second largest was found
        return second == Integer.MIN_VALUE ? -1 : second;
    }

    // Main method: takes user input for list elements and displays second largest
    public static void main(String[] args) {
        // Create Scanner object for reading user input from console
        Scanner scanner = new Scanner(System.in);

        // Prompt user for number of elements in the list
        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        // Create ArrayList to store list elements
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            list.add(scanner.nextInt()); // Read integer input and add to list
        }

        // Call findSecondLargest method to compute result
        int result = findSecondLargest(list);

        // Display result based on whether second largest was found
        if (result == -1) {
            System.out.println("No second largest element found.");
        } else {
            System.out.println("Second largest element: " + result);
        }

        // Close scanner to release system resources
        scanner.close();
    }
}
