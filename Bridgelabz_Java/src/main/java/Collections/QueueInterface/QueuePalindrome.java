
/*
 * Check if Queue is Palindrome
 * Check if elements in a queue form a palindrome (same forward and backward).
 * Input is taken from the user.
 *
 * Concepts: LinkedList, Queue, Stack, Scanner
 */

package main.java.Collections.QueueInterface;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class QueuePalindrome {

    /**
     * Method to check if queue elements form a palindrome.
     * Uses a stack to reverse order and compares with original.
     *
     * @param queue - Queue of integers to check
     * @return true if queue elements form a palindrome, false otherwise
     */
    public static boolean isPalindrome(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>(); // Use stack to reverse order
        Queue<Integer> temp = new LinkedList<>(queue); // Copy queue for comparison

        // Push all elements from queue to stack (reverses order)
        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }

        // Compare queue elements with stack (reversed order)
        while (!temp.isEmpty()) {
            if (!temp.poll().equals(stack.pop())) { // Mismatch found
                return false;
            }
        }
        return true; // All elements match - queue is palindrome
    }

    // Main method: takes user input for queue elements and checks palindrome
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
        boolean result = isPalindrome(new LinkedList<>(queue)); // Call method to check palindrome
        System.out.println("Is Palindrome: " + result);

        scanner.close(); // Release scanner resources
    }
}
