
/*
 * First N Natural Numbers Using Queue
 * Generate and print first N natural numbers using a Queue.
 * Input is taken from the user.
 *
 * Concepts: LinkedList, Queue, Scanner
 */

package main.java.Collections.QueueInterface;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FirstNNaturalNumbers {

    /**
     * Method to enqueue first N natural numbers (1, 2, 3, ..., N) into a queue.
     *
     * @param n - Number of natural numbers to generate
     * @return Queue containing numbers 1 through N
     */
    public static Queue<Integer> generateFirstNNaturalNumbers(int n) {
        Queue<Integer> queue = new LinkedList<>(); // Create queue to store numbers
        for (int i = 1; i <= n; i++) { // Iterate from 1 to N
            queue.add(i); // Add number to queue
        }
        return queue; // Return queue with N natural numbers
    }

    // Main method: takes user input for N and displays numbers from queue
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter N (number of natural numbers to generate): ");
        int n = scanner.nextInt();

        Queue<Integer> queue = generateFirstNNaturalNumbers(n); // Generate N natural numbers

        System.out.println("First " + n + " natural numbers from Queue:");
        // Print all elements by dequeuing from queue
        while (!queue.isEmpty()) {
            System.out.print(queue.poll() + " ");
        }
        System.out.println();

        scanner.close(); // Release scanner resources
    }
}
