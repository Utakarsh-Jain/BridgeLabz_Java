/*
 * Synchronized Block Demo
 * Problem Statement:
 * Demonstrate thread synchronization using synchronized blocks on a dedicated
 * lock object to prevent race conditions when updating a shared counter.
 *
 * Approach:
 * 1. Declare a private final Object lock inside SharedCounter.
 * 2. Guard both increment() and getCount() using synchronized (lock) so only
 *    one thread reads or modifies count at a time.
 * 3. Start two threads that each increment the counter 5 times and join() them.
 *
 * Name: Utakarsh Jain
 * Date: 24/10/2026
 */

class SharedCounter {
    private int count = 0;
    private final Object lock = new Object(); // dedicated monitor lock object

    // Safely increments count inside a synchronized critical section
    public void increment(String threadName) {
        synchronized (lock) {
            int temp = count;
            temp++;
            count = temp;
            System.out.println(threadName + " incremented count to: " + count);
        }
    }

    // Safely reads count under the same lock to guarantee visibility
    public int getCount() {
        synchronized (lock) {
            return count;
        }
    }
}

public class SynchronizedBlockDemo {

    public static void main(String[] args) throws InterruptedException {
        SharedCounter counter = new SharedCounter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                counter.increment("Thread-1");
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                counter.increment("Thread-2");
            }
        });

        t1.start(); // launch first thread
        t2.start(); // launch second thread
        t1.join();  // wait for Thread-1 completion
        t2.join();  // wait for Thread-2 completion

        System.out.println("Final count: " + counter.getCount());
    }
}
