/*
 * Atomic Counter Demo
 * Problem Statement:
 * Demonstrate lock-free, thread-safe integer increments using
 * java.util.concurrent.atomic.AtomicInteger across multiple concurrent threads.
 *
 * Approach:
 * 1. Create a shared AtomicInteger initialized to 0.
 * 2. Spawn two worker threads that each call incrementAndGet() 1000 times.
 * 3. Use join() on both threads so main waits until both finish.
 * 4. Verify the final counter value is exactly 2000 with no lost updates.
 *
 * Name: Utakarsh Jain
 * Date: 24/10/2026
 */

import java.util.concurrent.atomic.AtomicInteger;

class AtomicCounterTask implements Runnable {
    private final AtomicInteger counter; // shared atomic counter

    public AtomicCounterTask(AtomicInteger counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            counter.incrementAndGet(); // atomic CAS-based increment (thread-safe)
        }
    }
}

public class AtomicCounterDemo {

    public static void main(String[] args) throws InterruptedException {
        AtomicInteger counter = new AtomicInteger(0);

        Thread t1 = new Thread(new AtomicCounterTask(counter), "Thread-1");
        Thread t2 = new Thread(new AtomicCounterTask(counter), "Thread-2");

        t1.start(); // start first worker thread
        t2.start(); // start second worker thread

        t1.join(); // wait for Thread-1 to finish
        t2.join(); // wait for Thread-2 to finish

        System.out.println("Final atomic counter value: " + counter.get());
    }
}
