
/*
 * Count Occurrences of an Element in Queue
 * Count how many times a given element appears in a queue.
 * Input is taken from the user.
 *
 * Concepts: LinkedList, Queue, Scanner
 */

package main.java.Collections.QueueInterface;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class CountOccurrencesQueue {

    /**
     * Method to count occurrences of target element in queue.
     * Uses a temporary copy to avoid modifying the original queue.
     *
     * @param queue - Queue of integers to search
     * @param target - Element value to count occurrences of
     * @return Number of times target appears in queue
     */
    public static int countOccurrences(Queue<Integer> queue, int target) {
        int count = 0; // Initialize counter to zero
        Queue<Integer> temp = new LinkedList<>(queue); // Copy queue to preserve original

        // Iterate through all elements in temporary copy
        while (!temp.isEmpty()) {
            if (temp.poll() == target) { // Check if element matches target
                count++; // Increment counter
            }
        }
        return count; // Return total count
    }

    // Main method: takes user input for queue elements and target, displays count
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            queue.add(scanner.nextInt()); // Read integer input and add to queue
        }

        System.out.print("Enter element to count: ");
        int target = scanner.nextInt();

        System.out.println("Queue: " + queue);
        int count = countOccurrences(queue, target); // Call method to count occurrences
        System.out.println("Occurrences of " + target + ": " + count);

        scanner.close(); // Release scanner resources
    }
}
