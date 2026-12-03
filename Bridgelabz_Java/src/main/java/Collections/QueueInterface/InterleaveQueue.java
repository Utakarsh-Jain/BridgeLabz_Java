
/*
 * Interleave Two Halves of a Queue
 * Given a queue of even size, interleave the first half with the second half.
 * Example: [1, 2, 3, 4] -> [1, 3, 2, 4]
 * Input is taken from the user.
 *
 * Concepts: LinkedList, Queue, Scanner
 */

package main.java.Collections.QueueInterface;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class InterleaveQueue {

    /**
     * Method to interleave first half with second half of queue.
     * Takes elements alternately from first half and second half.
     *
     * @param queue - Queue of integers to interleave (must have even size)
     */
    public static void interleaveQueue(Queue<Integer> queue) {
        if (queue.size() % 2 != 0) { // Check if queue size is even
            System.out.println("Queue size must be even for interleaving.");
            return;
        }

        int halfSize = queue.size() / 2; // Calculate half size
        Queue<Integer> firstHalf = new LinkedList<>(); // Queue for first half elements

        // Move first half elements to separate queue
        for (int i = 0; i < halfSize; i++) {
            firstHalf.add(queue.poll());
        }

        // Interleave: take one from firstHalf, one from original queue (second half)
        Queue<Integer> result = new LinkedList<>();
        while (!firstHalf.isEmpty()) {
            result.add(firstHalf.poll()); // Add from first half
            result.add(queue.poll());     // Add from second half
        }

        // Copy result back to original queue
        queue.addAll(result);
    }

    // Main method: takes user input for queue elements and interleaves
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements (must be even): ");
        int n = scanner.nextInt();

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            queue.add(scanner.nextInt()); // Read integer input and add to queue
        }

        System.out.println("Original Queue: " + queue);
        interleaveQueue(queue); // Call method to interleave
        System.out.println("Interleaved Queue: " + queue);

        scanner.close(); // Release scanner resources
    }
}
