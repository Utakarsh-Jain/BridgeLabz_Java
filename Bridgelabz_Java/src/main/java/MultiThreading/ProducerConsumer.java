/*
 * Producer-Consumer with Shared Resource
 * Problem Statement:
 * Implement a Producer-Consumer program where a producer thread generates integer
 * tasks into a bounded shared queue and a consumer thread processes them safely.
 *
 * Approach:
 * 1. Design SharedResource backed by a bounded Queue<Integer> (capacity = 3).
 * 2. Synchronize produce() and consume() on the SharedResource monitor:
 *    - Producer waits via wait() while the queue is full.
 *    - Consumer waits via wait() while the queue is empty.
 *    - Both call notifyAll() after modifying the queue so waiting threads wake up.
 * 3. Start Producer and Consumer threads and join() them in main().
 *
 * Name: Utakarsh Jain
 * Date: 24/10/2026
 */

import java.util.LinkedList;
import java.util.Queue;

// Bounded buffer shared safely between Producer and Consumer
class SharedResource {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity = 3;

    // Adds a task to the queue; waits if buffer is full
    public synchronized void produce(int task) throws InterruptedException {
        while (queue.size() == capacity) { // use while loop to guard against spurious wakeups
            wait();
        }

        queue.add(task); // enqueue produced task
        System.out.println("Produced task: " + task);

        notifyAll(); // wake up waiting consumer threads
    }

    // Removes and returns a task from the queue; waits if buffer is empty
    public synchronized int consume() throws InterruptedException {
        while (queue.isEmpty()) { // wait until at least one task is available
            wait();
        }

        int task = queue.remove(); // dequeue task for processing
        System.out.println("Consumed task: " + task);

        notifyAll(); // wake up waiting producer threads
        return task;
    }
}

class Producer implements Runnable {
    private final SharedResource resource;
    private final int totalTasks;

    public Producer(SharedResource resource, int totalTasks) {
        this.resource = resource;
        this.totalTasks = totalTasks;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= totalTasks; i++) {
                resource.produce(i); // produce sequential task IDs
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // restore interrupt flag
            System.out.println("Producer interrupted.");
        }
    }
}

class Consumer implements Runnable {
    private final SharedResource resource;
    private final int totalTasks;

    public Consumer(SharedResource resource, int totalTasks) {
        this.resource = resource;
        this.totalTasks = totalTasks;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= totalTasks; i++) {
                resource.consume(); // consume each generated task
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // restore interrupt flag
            System.out.println("Consumer interrupted.");
        }
    }
}

public class ProducerConsumer {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();
        int totalTasks = 5;

        Thread producer = new Thread(new Producer(resource, totalTasks));
        Thread consumer = new Thread(new Consumer(resource, totalTasks));

        producer.start(); // start producer thread
        consumer.start(); // start consumer thread

        try {
            producer.join(); // wait for producer to finish
            consumer.join(); // wait for consumer to finish
            System.out.println("All tasks processed successfully.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted.");
        }
    }
}
