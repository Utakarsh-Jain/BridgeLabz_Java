/*
 * Simple Threaded Counter (Ordered Round-Robin Printing)
 * Problem Statement:
 * Create a multithreaded program that counts sequentially from 1 to a user-specified
 * limit using multiple threads in synchronized round-robin order.
 *
 * Approach:
 * 1. Read the counting limit from the user with Scanner and validate it (> 0).
 * 2. Share a synchronized Counter object across 3 threads (IDs 0, 1, 2).
 * 3. Each thread checks whether ((count - 1) % totalThreads == threadId):
 *    - If it is its turn, it prints count, increments count, and calls notifyAll().
 *    - Otherwise, it calls wait() until its turn arrives.
 * 4. Call notifyAll() after the loop so no waiting thread remains blocked at the end.
 *
 * Name: Utakarsh Jain
 * Date: 24/10/2026
 */

import java.util.Scanner;

class Counter {
    private int count = 1;
    private final int limit;
    private final int totalThreads;

    public Counter(int limit, int totalThreads) {
        this.limit = limit;
        this.totalThreads = totalThreads;
    }

    // Coordinates threads so count is printed strictly in ascending order
    public synchronized void printCount(int threadId) {
        while (count <= limit) {
            // Check if current count belongs to this thread in round-robin turn
            if ((count - 1) % totalThreads == threadId) {
                System.out.println("Thread " + (threadId + 1) + ": " + count);
                count++;
                notifyAll(); // wake other threads to check the new count
            } else {
                try {
                    wait(); // wait until another thread advances count
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
        notifyAll(); // ensure any remaining waiting threads exit cleanly
    }
}

public class SimpleThreadedCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter counting limit: ");
            int limit = sc.nextInt();
            if (limit < 1) {
                System.out.println("Limit must be a positive integer.");
                return;
            }

            int totalThreads = 3;
            Counter counter = new Counter(limit, totalThreads);
            Thread[] threads = new Thread[totalThreads];

            // Create and start 3 worker threads
            for (int i = 0; i < totalThreads; i++) {
                final int threadId = i;
                threads[i] = new Thread(() -> counter.printCount(threadId));
                threads[i].start();
            }

            // Wait for all threads to finish counting
            for (Thread thread : threads) {
                thread.join();
            }
            System.out.println("Counting completed.");
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid input! Please enter an integer.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted.");
        } finally {
            sc.close(); // release scanner resource
        }
    }
}
