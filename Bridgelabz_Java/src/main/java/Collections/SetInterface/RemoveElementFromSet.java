
/*
 * Remove All Occurrences of an Element from a Set
 * Remove a specific element from a set if it exists.
 * Input is taken from the user.
 *
 * Concepts: HashSet, Set, Scanner
 */

package main.java.Collections.SetInterface;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class RemoveElementFromSet {

    /**
     * Method to remove an element from set if it exists.
     *
     * @param set    - Set to remove element from
     * @param element - Element to remove
     * @return true if element was present and removed, false otherwise
     */
    public static <E> boolean removeElement(Set<E> set, E element) {
        return set.remove(element); // Set.remove returns true if element was present
    }

    // Main method: takes user input for set and element to remove
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            set.add(scanner.nextInt()); // Read integer and add to set
        }

        System.out.println("Original Set: " + set);

        System.out.print("Enter element to remove: ");
        int element = scanner.nextInt();

        boolean removed = removeElement(set, element); // Call method to remove element
        if (removed) {
            System.out.println("Element " + element + " removed successfully.");
        } else {
            System.out.println("Element " + element + " not found in set.");
        }

        System.out.println("Updated Set: " + set);

        scanner.close(); // Release scanner resources
    }
}
