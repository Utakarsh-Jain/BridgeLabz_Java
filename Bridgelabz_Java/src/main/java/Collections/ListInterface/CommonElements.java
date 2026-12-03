
/*
 * Find Common Elements Between Two Lists
 * Given two lists of integers, find elements that are present in both lists.
 * Input is taken from the user.
 *
 * Concepts: ArrayList, List, HashSet, Scanner
 */

package main.java.Collections.ListInterface;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class CommonElements {

    /**
     * Method to find common elements between two lists.
     * Uses HashSet for O(1) lookup to efficiently check if an element from list1 exists in list2.
     *
     * @param list1 - First list of integers
     * @param list2 - Second list of integers
     * @return List of integers that are present in both lists
     */
    public static List<Integer> findCommonElements(List<Integer> list1, List<Integer> list2) {
        // Convert list2 to HashSet for O(1) contains() lookup
        Set<Integer> set2 = new HashSet<>(list2);
        // List to store common elements without duplicates
        List<Integer> common = new ArrayList<>();

        // Iterate through each element in list1
        for (Integer num : list1) {
            // Check if element exists in list2 and hasn't been added to common list yet
            if (set2.contains(num) && !common.contains(num)) {
                common.add(num); // Add common element to result list
            }
        }

        return common; // Return list of common elements
    }

    // Main method: takes user input for two lists and displays common elements
    public static void main(String[] args) {
        // Create Scanner object for reading user input from console
        Scanner scanner = new Scanner(System.in);

        // Prompt user for number of elements in first list
        System.out.print("Enter number of elements in List 1: ");
        int n1 = scanner.nextInt();
        scanner.nextLine(); // Consume newline character left in buffer

        // Create ArrayList to store first list elements
        List<Integer> list1 = new ArrayList<>();
        for (int i = 0; i < n1; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            list1.add(scanner.nextInt()); // Read integer input and add to list1
        }

        // Prompt user for number of elements in second list
        System.out.print("Enter number of elements in List 2: ");
        int n2 = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        // Create ArrayList to store second list elements
        List<Integer> list2 = new ArrayList<>();
        for (int i = 0; i < n2; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            list2.add(scanner.nextInt()); // Read integer input and add to list2
        }

        // Call findCommonElements method to compute intersection of both lists
        List<Integer> common = findCommonElements(list1, list2);

        // Display the common elements found
        System.out.println("Common elements: " + common);

        // Close scanner to release system resources
        scanner.close();
    }
}
