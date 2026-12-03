
/*
 * Get Size of Largest Set Among Multiple Sets
 * Given multiple sets, find which set has the most elements and return its size.
 * Input is taken from the user.
 *
 * Concepts: HashSet, Set, Scanner, ArrayList
 */

package main.java.Collections.SetInterface;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class LargestSetSize {

    /**
     * Method to find size of largest set among multiple sets.
     * Iterates through all sets and tracks maximum size.
     *
     * @param sets - List of sets to compare
     * @return Size of the largest set
     */
    public static int findLargestSetSize(List<Set<Integer>> sets) {
        int maxSize = 0; // Track maximum size found
        for (Set<Integer> set : sets) { // Iterate over all sets
            int currentSize = set.size(); // Get size of current set
            if (currentSize > maxSize) { // Update max if current is larger
                maxSize = currentSize;
            }
        }
        return maxSize; // Return largest set size
    }

    // Main method: takes user input for multiple sets and displays largest size
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of sets: ");
        int numSets = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        List<Set<Integer>> sets = new ArrayList<>();
        for (int i = 0; i < numSets; i++) {
            System.out.println("\nSet " + (i + 1) + ":");
            System.out.print("Enter number of elements: ");
            int n = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            Set<Integer> set = new HashSet<>();
            for (int j = 0; j < n; j++) {
                System.out.print("Enter element " + (j + 1) + ": ");
                set.add(scanner.nextInt()); // Read integer and add to set
            }
            sets.add(set);
        }

        // Display all sets entered by user
        for (int i = 0; i < sets.size(); i++) {
            System.out.println("Set " + (i + 1) + ": " + sets.get(i));
        }

        int largestSize = findLargestSetSize(sets); // Call method to find largest size
        System.out.println("Size of largest set: " + largestSize);

        scanner.close(); // Release scanner resources
    }
}
