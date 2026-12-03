
/*
 * Check if Two Sets Are Disjoint
 * Determine if two sets have no common elements (disjoint sets).
 * Input is taken from the user.
 *
 * Concepts: HashSet, Set, Scanner
 */

package main.java.Collections.SetInterface;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class DisjointSets {

    /**
     * Method to check if two sets are disjoint (have no common elements).
     * Iterates through set1 and checks if any element exists in set2.
     *
     * @param set1 - First set
     * @param set2 - Second set
     * @return true if sets have no common elements, false otherwise
     */
    public static <E> boolean areDisjoint(Set<E> set1, Set<E> set2) {
        // Iterate over elements of set1
        for (E element : set1) {
            // Check if element exists in set2
            if (set2.contains(element)) {
                return false; // Found common element, not disjoint
            }
        }
        return true; // No common elements found, sets are disjoint
    }

    // Main method: takes user input for two sets and checks if disjoint
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements in Set 1: ");
        int n1 = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Set<Integer> set1 = new HashSet<>();
        for (int i = 0; i < n1; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            set1.add(scanner.nextInt()); // Read integer and add to set1
        }

        System.out.print("Enter number of elements in Set 2: ");
        int n2 = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Set<Integer> set2 = new HashSet<>();
        for (int i = 0; i < n2; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            set2.add(scanner.nextInt()); // Read integer and add to set2
        }

        System.out.println("Set1: " + set1);
        System.out.println("Set2: " + set2);

        boolean result = areDisjoint(set1, set2); // Check if sets are disjoint
        System.out.println("Are sets disjoint? " + result);

        scanner.close(); // Release scanner resources
    }
}
