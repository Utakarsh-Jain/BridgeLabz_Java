
/*
 * Union and Intersection of Two Sets
 * Given two sets, compute their union and intersection.
 * Input is taken from the user.
 *
 * Concepts: HashSet, Set, Scanner
 */

package main.java.Collections.SetInterface;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class UnionAndIntersection {
    /**
     * Method to compute union of two sets.
     * Union = all elements from both sets (no duplicates).
     *
     * @param set1 - First set
     * @param set2 - Second set
     * @return Set containing union of both sets
     */
    public static <E> Set<E> union(Set<E> set1, Set<E> set2) {
        Set<E> result = new HashSet<>(set1); // Start with all elements from set1
        result.addAll(set2); // Add all elements from set2
        return result;
    }

    /**
     * Method to compute intersection of two sets.
     * Intersection = elements present in both sets.
     *
     * @param set1 - First set
     * @param set2 - Second set
     * @return Set containing intersection of both sets
     */
    public static <E> Set<E> intersection(Set<E> set1, Set<E> set2) {
        Set<E> result = new HashSet<>(set1); // Start with all elements from set1
        result.retainAll(set2); // Keep only elements that are also in set2
        return result;
    }

    // Main method: takes user input for two sets and displays union and intersection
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

        Set<Integer> union = union(set1, set2); // Compute union
        System.out.println("Union: " + union);

        Set<Integer> intersection = intersection(set1, set2); // Compute intersection
        System.out.println("Intersection: " + intersection);

        scanner.close(); // Release scanner resources
    }
}
