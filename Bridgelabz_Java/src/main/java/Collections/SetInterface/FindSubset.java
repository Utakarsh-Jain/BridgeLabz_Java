
/*
 * Find Subsets
 * Check if one set is a subset of another.
 * Input is taken from the user.
 *
 * Concepts: HashSet, Set, Scanner
 */

package main.java.Collections.SetInterface;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class FindSubset {
    /**
     * Method to check if one set is a subset of another.
     * Uses Set.containsAll() which returns true if set2 contains all elements of set1.
     *
     * @param set1 - Potential subset
     * @param set2 - Potential superset
     * @return true if set1 is a subset of set2, false otherwise
     */
    public static <E> boolean isSubset(Set<E> set1, Set<E> set2) {
        return set2.containsAll(set1); // Check if set2 contains all elements of set1
    }

    // Main method: takes user input for two sets and checks subset relationship
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements in Set 1 (subset candidate): ");
        int n1 = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Set<Integer> set1 = new HashSet<>();
        for (int i = 0; i < n1; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            set1.add(scanner.nextInt()); // Read integer and add to set1
        }

        System.out.print("Enter number of elements in Set 2 (superset candidate): ");
        int n2 = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Set<Integer> set2 = new HashSet<>();
        for (int i = 0; i < n2; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            set2.add(scanner.nextInt()); // Read integer and add to set2
        }

        System.out.println("Set1: " + set1);
        System.out.println("Set2: " + set2);

        boolean result = isSubset(set1, set2); // Check if set1 is subset of set2
        System.out.println("Is Set1 a subset of Set2? " + result);

        scanner.close(); // Release scanner resources
    }
}
