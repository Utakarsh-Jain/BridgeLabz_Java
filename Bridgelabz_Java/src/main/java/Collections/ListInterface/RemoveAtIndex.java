
/*
 * Remove Element at Specific Index
 * Remove an element from a list at a given index and shift remaining elements.
 * Input is taken from the user.
 *
 * Concepts: ArrayList, List, Scanner
 */

package main.java.Collections.ListInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RemoveAtIndex {

    /**
     * Method to remove an element at a specific index from the list.
     * All elements after the removed index are shifted left by one position.
     *
     * @param list  - List of integers to remove element from
     * @param index - Position of element to remove (0-based index)
     */
    public static void removeAtIndex(List<Integer> list, int index) {
        // Validate index bounds: index must be non-negative and less than list size
        if (index < 0 || index >= list.size()) {
            System.out.println("Invalid index: " + index); // Print error message for invalid index
            return; // Exit method without making changes
        }
        list.remove(index); // Remove element at specified index; remaining elements shift left
    }

    // Main method: takes user input for list and index, displays result after removal
    public static void main(String[] args) {
        // Create Scanner object for reading user input from console
        Scanner scanner = new Scanner(System.in);

        // Prompt user for number of elements in the list
        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        // Create ArrayList to store list elements
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            list.add(scanner.nextInt()); // Read integer input and add to list
        }

        // Display original list before removal
        System.out.println("Original List: " + list);

        // Prompt user for index of element to remove
        System.out.print("Enter index to remove: ");
        int index = scanner.nextInt();

        // Call removeAtIndex method to remove element at specified position
        removeAtIndex(list, index);

        // Display list after element removal
        System.out.println("List after removal: " + list);

        // Close scanner to release system resources
        scanner.close();
    }
}
