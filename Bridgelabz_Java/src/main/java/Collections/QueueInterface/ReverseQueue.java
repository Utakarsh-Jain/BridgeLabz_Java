
/*
 * Reverse a Queue
 * Reverse the elements of a queue using only queue operations (add, remove, isEmpty).
 * Input is taken from the user.
 *
 * Concepts: LinkedList, Queue, Scanner
 */

package main.java.Collections.QueueInterface;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ReverseQueue {
    /**
     * Method to reverse a queue using recursion.
     * Removes front element, recursively reverses rest, then adds removed element to end.
     *
     * @param queue - Queue of integers to reverse in-place
     */
    public static void reverseQueue(Queue<Integer> queue) {
        if (queue.isEmpty()) {
            return; // Base case: empty queue
        }
        int element = queue.poll(); // Remove front element
        reverseQueue(queue);        // Recursively reverse remaining elements
        queue.add(element);         // Add removed element to end
    }

    // Main method: takes user input for queue elements, reverses, and displays
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            queue.add(scanner.nextInt()); // Read integer input and add to queue
        }

        System.out.println("Original Queue: " + queue);
        reverseQueue(queue); // Call method to reverse queue
        System.out.println("Reversed Queue: " + queue);

        scanner.close(); // Release scanner resources
    }
}
