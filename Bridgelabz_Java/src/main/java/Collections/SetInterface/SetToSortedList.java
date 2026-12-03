
/*
 * Convert a Set to a Sorted List
 * Convert a HashSet of integers into a sorted list in ascending order.
 * Input is taken from the user.
 *
 * Concepts: HashSet, Set, List, Scanner
 */

package main.java.Collections.SetInterface;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class SetToSortedList {
    /**
     * Method to convert a Set to a sorted List in ascending order.
     *
     * @param set - Set of elements to convert and sort
     * @return Sorted List containing all elements from set
     */
    public static <E extends Comparable<E>> List<E> setToSortedList(Set<E> set) {
        List<E> list = new ArrayList<>(set); // Copy set elements to list
        list.sort(null); // Sort list in natural ascending order
        return list; // Return sorted list
    }

    // Main method: takes user input for set elements and displays sorted list
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            set.add(scanner.nextInt()); // Read integer and add to set
        }

        System.out.println("Set: " + set);

        List<Integer> list = setToSortedList(set); // Convert set to sorted list
        System.out.println("Sorted List: " + list);

        scanner.close(); // Release scanner resources
    }
}
