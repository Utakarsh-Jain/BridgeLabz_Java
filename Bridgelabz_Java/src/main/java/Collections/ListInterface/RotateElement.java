
/*
 * Rotate Elements in a List
 * Rotate the elements of a list by a given number of positions.
 * Input is taken from the user.
 *
 * Concepts: ArrayList, List, Scanner
 */

package main.java.Collections.ListInterface;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RotateElement {
    /**
     * Method to rotate list by given number of positions.
     * Moves first element to end repeatedly for 'position' times.
     *
     * @param list      - List of integers to rotate
     * @param position  - Number of positions to rotate left
     */
    static void RotateList(List<Integer> list, int position) {
        int size = list.size();
        if (size == 0) { // check if the list is empty
            return;
        }
        position = position % size; // handle rotation greater than list size
        for (int i = 0; i < position; i++) { // iterate for each rotation step
            int temp = list.get(0); // store the first element
            list.remove(0); // remove the first element
            list.add(temp); // add the first element to the end
        }
    }

    // Main method: takes user input for list and rotation positions, displays rotated list
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            list.add(scanner.nextInt());
        }

        System.out.println("Original List: " + list);

        System.out.print("Enter number of positions to rotate: ");
        int positions = scanner.nextInt();

        RotateList(list, positions); // rotate the list by given positions

        System.out.println("Rotated List: " + list);

        scanner.close();
    }
}
