/*

Atomic Counter Demo
Problem Statement: Demonstrate atomic operations using java.util.concurrent.atomic.AtomicInteger.
Approach: Use AtomicInteger for thread-safe counter increments without explicit synchronization.

*/

import java.util.concurrent.atomic.AtomicInteger;

class AtomicCounterTask implements Runnable {
    private final AtomicInteger counter;

    public AtomicCounterTask(AtomicInteger counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 1000; i++) {
            counter.incrementAndGet();
        }
    }
}

public class AtomicCounterDemo {

    public static void main(String[] args) throws InterruptedException {
        AtomicInteger counter = new AtomicInteger(0);

        Thread t1 = new Thread(new AtomicCounterTask(counter), "Thread-1");
        Thread t2 = new Thread(new AtomicCounterTask(counter), "Thread-2");

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Final atomic counter value: " + counter.get());
    }
}
