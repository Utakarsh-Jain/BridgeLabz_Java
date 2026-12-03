
/*
 * Reverse a List
 * Write a program to reverse the elements of a given List without using built-in reverse methods.
 * Implement it for both ArrayList and LinkedList.
 *
 * Concepts: ArrayList, LinkedList, List
 */

package main.java.Collections.ListInterface;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ReverseAList {

    /**
     * Method to reverse a list using two-pointer technique.
     * Swaps elements from both ends moving toward the center.
     *
     * @param list - List of integers to reverse in-place
     */
    // Reverse the list using two pointers
    static void reverseList(List<Integer> list) {
        // Initialize left pointer at start and right pointer at end of list
        int left = 0;
        int right = list.size() - 1;

        // Continue swapping until pointers meet or cross
        while (left < right) {
            // Store left element in temporary variable
            int temp = list.get(left);
            // Move right element to left position
            list.set(left, list.get(right));
            // Move stored left element to right position
            list.set(right, temp);

            // Move pointers toward center
            left++;   // Increment left pointer
            right--;  // Decrement right pointer
        }
    }

    // Main method: demonstrates reversing both ArrayList and LinkedList
    public static void main(String[] args) {
        // Using ArrayList
        List<Integer> arrayList = new ArrayList<>();
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);

        System.out.println("Original ArrayList: " + arrayList);
        reverseList(arrayList); // Reverse the ArrayList
        System.out.println("Reversed ArrayList: " + arrayList);

        // Using LinkedList
        List<Integer> linkedList = new LinkedList<>();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        linkedList.add(4);
        linkedList.add(5);

        System.out.println("Original LinkedList: " + linkedList);
        reverseList(linkedList); // Reverse the LinkedList
        System.out.println("Reversed LinkedList: " + linkedList);
    }
}
