
/*
 * Find Elements Present in Set A but Not in Set B
 * Compute the difference A - B (elements in A that are not in B).
 * Input is taken from the user.
 *
 * Concepts: HashSet, Set, Scanner
 */

package main.java.Collections.SetInterface;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class SetDifference {

    /**
     * Method to compute set difference: elements in set1 but not in set2.
     *
     * @param set1 - First set (minuend)
     * @param set2 - Second set (subtrahend)
     * @return New set containing elements in set1 but not in set2
     */
    public static <E> Set<E> setDifference(Set<E> set1, Set<E> set2) {
        Set<E> result = new HashSet<>(set1); // Copy all elements from set1
        result.removeAll(set2); // Remove elements that are also in set2
        return result;
    }

    // Main method: takes user input for two sets and displays difference
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements in Set A: ");
        int n1 = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Set<Integer> setA = new HashSet<>();
        for (int i = 0; i < n1; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            setA.add(scanner.nextInt()); // Read integer and add to setA
        }

        System.out.print("Enter number of elements in Set B: ");
        int n2 = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Set<Integer> setB = new HashSet<>();
        for (int i = 0; i < n2; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            setB.add(scanner.nextInt()); // Read integer and add to setB
        }

        System.out.println("Set A: " + setA);
        System.out.println("Set B: " + setB);

        Set<Integer> difference = setDifference(setA, setB); // Call method to compute difference
        System.out.println("A - B (elements in A but not in B): " + difference);

        scanner.close(); // Release scanner resources
    }
}
