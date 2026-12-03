
/*
 * Check if Two Sets Are Equal
 * Compare two sets and determine if they contain the same elements, regardless of order.
 * Input is taken from the user.
 *
 * Concepts: HashSet, Set, Scanner
 */

package main.java.Collections.SetInterface;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class CheckTwoSets {
    /**
     * Method to check if two sets are equal (contain same elements).
     * Uses Set.equals() which compares elements regardless of order.
     *
     * @param set1 - First set to compare
     * @param set2 - Second set to compare
     * @return true if both sets contain the same elements, false otherwise
     */
    public static <E> boolean areSetsEqual(Set<E> set1, Set<E> set2) {
        if (set1 == null || set2 == null) { // Check if either set is null
            return false;
        }
        return set1.equals(set2); // Set.equals() compares elements regardless of order
    }

    // Main method: takes user input for two sets and checks if they are equal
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

        boolean result = areSetsEqual(set1, set2); // Check if sets are equal
        System.out.println("Are the sets equal? " + result);

        scanner.close(); // Release scanner resources
    }
}
