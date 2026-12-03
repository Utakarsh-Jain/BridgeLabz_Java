
/*
 * Find Maximum Element in Queue
 * Find the maximum element in a queue without modifying the original queue.
 * Input is taken from the user.
 *
 * Concepts: LinkedList, Queue, Scanner
 */

package main.java.Collections.QueueInterface;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class MaxInQueue {

    /**
     * Method to find maximum element in queue without modifying original queue.
     * Uses a temporary copy to iterate through elements.
     *
     * @param queue - Queue of integers to find maximum from
     * @return Maximum element, or Integer.MIN_VALUE if queue is empty
     */
    public static int findMax(Queue<Integer> queue) {
        if (queue.isEmpty()) { // Check if queue is empty
            return Integer.MIN_VALUE;
        }
        int max = Integer.MIN_VALUE; // Initialize max to minimum possible value
        Queue<Integer> temp = new LinkedList<>(queue); // Copy queue to preserve original

        // Iterate through all elements in temporary copy
        while (!temp.isEmpty()) {
            int val = temp.poll(); // Get element from queue
            if (val > max) { // Update max if current value is greater
                max = val;
            }
        }
        return max; // Return maximum element found
    }

    // Main method: takes user input for queue elements and displays maximum
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            queue.add(scanner.nextInt()); // Read integer input and add to queue
        }

        System.out.println("Queue: " + queue);
        int max = findMax(queue); // Call method to find maximum
        System.out.println("Maximum element: " + max);

        scanner.close(); // Release scanner resources
    }
}
