
/*
 * Implement a Stack Using Queues
 * Implement a stack data structure using two queues and support push, pop, and top operations.
 * Input is taken from the user.
 *
 * Concepts: LinkedList, Queue, Scanner
 */

package main.java.Collections.QueueInterface;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class StackUsingQueue {
    private Queue<Integer> q1 = new LinkedList<>(); // Primary queue for stack operations
    private Queue<Integer> q2 = new LinkedList<>(); // Secondary queue for temporary storage

    /**
     * Method to push an element onto the stack.
     * Simply adds element to q1.
     *
     * @param x - Element to push onto stack
     */
    public void push(int x) {
        q1.add(x);
        System.out.println("Pushed: " + x);
    }

    /**
     * Method to pop (remove and return) the top element from stack.
     * Moves all elements except last to q2, removes last, then swaps queues.
     *
     * @return Popped element, or -1 if stack is empty
     */
    public int pop() {
        if (q1.isEmpty()) { // Check if stack is empty
            System.out.println("Stack is empty");
            return -1;
        }
        // Move all elements except the last one to q2
        while (q1.size() > 1) {
            q2.add(q1.poll());
        }
        int top = q1.poll(); // Last element is the top of stack
        System.out.println("Popped: " + top);
        // Swap queues so q1 becomes the main queue again
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
        return top;
    }

    /**
     * Method to return the top element without removing it.
     * Similar to pop but keeps the element in the queue.
     *
     * @return Top element, or -1 if stack is empty
     */
    public int top() {
        if (q1.isEmpty()) { // Check if stack is empty
            System.out.println("Stack is empty");
            return -1;
        }
        // Similar to pop but keep the element
        while (q1.size() > 1) {
            q2.add(q1.poll());
        }
        int top = q1.poll(); // Get top element
        System.out.println("Top: " + top);
        q2.add(top);         // Add top element back to q2
        // Swap queues
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
        return top;
    }

    // Main method: takes user input for stack operations
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StackUsingQueue stack = new StackUsingQueue();

        System.out.print("Enter number of elements to push: ");
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            stack.push(scanner.nextInt()); // Push element onto stack
        }

        System.out.print("Enter number of top operations: ");
        int t = scanner.nextInt();
        for (int i = 0; i < t; i++) {
            stack.top(); // View top element
        }

        System.out.print("Enter number of pop operations: ");
        int p = scanner.nextInt();
        for (int i = 0; i < p; i++) {
            stack.pop(); // Pop element from stack
        }

        scanner.close(); // Release scanner resources
    }
}
