
/*
 * Remove Duplicates While Preserving Order
 * Remove duplicate elements from a list while maintaining the original order of elements.
 * Input is taken from the user.
 *
 * Concepts: ArrayList, List, Scanner
 */

package main.java.Collections.ListInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RemoveDuplicates {
    /**
     * Method to remove duplicate elements while preserving original order.
     * Creates a result list with only the first occurrence of each element.
     *
     * @param list - List of integers to remove duplicates from
     */
    public static void removeDuplicates(List<Integer> list) {
        // Create result list to store unique elements in order of first appearance
        List<Integer> result = new ArrayList<>();

        // Iterate through each element in the original list
        for (Integer element : list) {
            // Add element to result only if it hasn't been added before
            if (!result.contains(element)) {
                result.add(element);
            }
        }

        // Clear original list and replace with unique elements
        list.clear();
        list.addAll(result);
    }

    // Main method: takes user input for list elements and displays result after removing duplicates
    public static void main(String[] args) {
        // Create Scanner object for reading user input from console
        Scanner scanner = new Scanner(System.in);

        // Prompt user for number of elements
        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        // Create ArrayList to store list elements
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            list.add(scanner.nextInt()); // Read integer input and add to list
        }

        // Display original list before removing duplicates
        System.out.println("Original List: " + list);

        // Call removeDuplicates method to remove duplicate elements in-place
        removeDuplicates(list);

        // Display list after removing duplicates while preserving order
        System.out.println("List after removing duplicates: " + list);

        // Close scanner to release system resources
        scanner.close();
    }
}
