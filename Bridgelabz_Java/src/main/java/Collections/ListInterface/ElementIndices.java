
/*
 * Find All Indices of an Element in a List
 * Given a list and a target element, find all indices where the element occurs.
 * Input is taken from the user.
 *
 * Concepts: ArrayList, List, Scanner
 */

package main.java.Collections.ListInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ElementIndices {

    /**
     * Method to find all indices of a target element in a list.
     * Iterates through the list and records positions where the element matches.
     *
     * @param list  - List of integers to search through
     * @param target - The integer value to find indices for
     * @return List of integer indices where target element occurs
     */
    public static List<Integer> findIndices(List<Integer> list, int target) {
        // Create ArrayList to store indices where target element is found
        List<Integer> indices = new ArrayList<>();

        // Iterate through list using index-based loop
        for (int i = 0; i < list.size(); i++) {
            // Check if element at current index matches target value
            if (list.get(i) == target) {
                indices.add(i); // Store the index where match is found
            }
        }

        return indices; // Return list of all matching indices
    }

    // Main method: takes user input for list and target element, displays all indices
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

        // Prompt user for the target element to search for
        System.out.print("Enter target element to find: ");
        int target = scanner.nextInt();

        // Call findIndices method to get all positions of target element
        List<Integer> indices = findIndices(list, target);

        // Display the indices where target element occurs
        System.out.println("Indices of " + target + ": " + indices);

        // Close scanner to release system resources
        scanner.close();
    }
}
