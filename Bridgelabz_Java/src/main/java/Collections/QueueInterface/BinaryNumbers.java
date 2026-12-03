
/*
 * Generate Binary Numbers Using a Queue
 * Generate the first N binary numbers (as strings) using a queue.
 * Input is taken from the user.
 *
 * Concepts: LinkedList, Queue, Scanner
 */

package main.java.Collections.QueueInterface;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class BinaryNumbers {

    /**
     * Method to generate first N binary numbers using a queue.
     * Uses the property that appending '0' and '1' to a binary number
     * generates the next two binary numbers in sequence.
     *
     * @param n - Number of binary numbers to generate
     */
    public static void generateBinaryNumbers(int n) {
        if (n <= 0) {
            return; // Exit if N is non-positive
        }

        Queue<String> queue = new LinkedList<>(); // Create queue to store binary strings
        queue.add("1"); // Start with binary number "1"

        // Generate and print N binary numbers
        for (int i = 0; i < n; i++) {
            String current = queue.poll(); // Remove front element
            System.out.print(current + " "); // Print current binary number

            // Generate next two binary numbers by appending '0' and '1'
            queue.add(current + "0");
            queue.add(current + "1");
        }
    }

    // Main method: takes user input for N and generates binary numbers using queue
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter N (number of binary numbers to generate): ");
        int N = scanner.nextInt();

        System.out.println("First " + N + " Binary Numbers:");
        generateBinaryNumbers(N); // Call method to generate binary numbers
        System.out.println();

        scanner.close(); // Release scanner resources
    }
}
