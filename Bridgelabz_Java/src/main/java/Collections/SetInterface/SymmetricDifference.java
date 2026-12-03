
/*
 * Symmetric Difference
 * Find the symmetric difference (elements present in either set but not in both) of two sets.
 * Input is taken from the user.
 *
 * Concepts: HashSet, Set, Scanner
 */

package main.java.Collections.SetInterface;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class SymmetricDifference {
    /**
     * Method to find symmetric difference of two sets.
     * Symmetric difference = elements in either set but not in both.
     *
     * @param set1 - First set
     * @param set2 - Second set
     * @return Set containing symmetric difference
     */
    public static <E> Set<E> symmetricDifference(Set<E> set1, Set<E> set2) {
        Set<E> result = new HashSet<>(set1); // Start with all elements from set1
        result.addAll(set2); // Add all elements from set2 (union)
        Set<E> intersection = new HashSet<>(set1); // Find intersection
        intersection.retainAll(set2); // Keep only common elements
        result.removeAll(intersection); // Remove intersection from union = symmetric difference
        return result;
    }

    // Main method: takes user input for two sets and displays symmetric difference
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

        Set<Integer> symmetricDifference = symmetricDifference(set1, set2); // Call method
        System.out.println("Symmetric Difference: " + symmetricDifference);

        scanner.close(); // Release scanner resources
    }
}
