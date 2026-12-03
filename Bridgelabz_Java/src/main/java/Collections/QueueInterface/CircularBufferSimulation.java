
/*
 * Circular Buffer Simulation
 * Implement a circular buffer (fixed-size queue) using an array-based queue.
 * When full, overwrite the oldest element.
 * Input is taken from the user.
 *
 * Concepts: Array, Queue (circular), Scanner
 */

package main.java.Collections.QueueInterface;

import java.util.Scanner;

public class CircularBufferSimulation {
    private int[] buffer;        // Array to store buffer elements
    private int front;           // Front pointer index
    private int rear;            // Rear pointer index
    private int size;            // Current number of elements in buffer
    private int capacity;        // Maximum capacity of buffer

    // Constructor: initialize circular buffer with given capacity
    public CircularBufferSimulation(int capacity) {
        this.capacity = capacity;
        buffer = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    /**
     * Method to enqueue (add) an element to the circular buffer.
     * If buffer is full, overwrites the oldest element.
     *
     * @param item - Element to add to buffer
     */
    public void enqueue(int item) {
        if (isFull()) {
            front = (front + 1) % capacity; // Overwrite oldest: move front forward
        } else {
            size++; // Increment size if not full
        }
        rear = (rear + 1) % capacity; // Move rear forward (circularly)
        buffer[rear] = item; // Store item at rear position
    }

    /**
     * Method to dequeue (remove) element from front of buffer.
     *
     * @return The removed element, or throws exception if empty
     */
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Buffer is empty"); // Throw if buffer empty
        }
        int item = buffer[front]; // Get element at front
        front = (front + 1) % capacity; // Move front forward (circularly)
        size--; // Decrement size
        return item; // Return removed element
    }

    // Check if buffer is full
    public boolean isFull() {
        return size == capacity;
    }

    // Check if buffer is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Display all elements currently in buffer
    public void display() {
        System.out.print("Buffer: ");
        for (int i = 0; i < size; i++) {
            System.out.print(buffer[(front + i) % capacity] + " "); // Print element at circular position
        }
        System.out.println();
    }

    // Main method: takes user input for buffer operations
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter buffer capacity: ");
        int capacity = scanner.nextInt();

        CircularBufferSimulation cb = new CircularBufferSimulation(capacity);

        System.out.print("Enter number of elements to enqueue: ");
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            int item = scanner.nextInt();
            cb.enqueue(item); // Add element to buffer
        }

        cb.display(); // Display buffer contents

        System.out.print("Enter number of elements to dequeue: ");
        int d = scanner.nextInt();

        for (int i = 0; i < d; i++) {
            if (!cb.isEmpty()) {
                System.out.println("Dequeued: " + cb.dequeue()); // Remove and display element
            }
        }

        cb.display(); // Display buffer after dequeues

        scanner.close(); // Release scanner resources
    }
}
