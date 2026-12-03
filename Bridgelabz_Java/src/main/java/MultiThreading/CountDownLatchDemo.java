/*
 * CountDownLatch Demo
 * Problem Statement:
 * Demonstrate CountDownLatch to coordinate multiple worker threads so that the
 * main thread waits until every worker completes its task before proceeding.
 *
 * Approach:
 * 1. Initialize a CountDownLatch with count = workerCount (3).
 * 2. Pass the latch to each WorkerTask thread; each worker calls latch.countDown()
 *    inside a finally block upon finishing.
 * 3. Call latch.await() in main() to block until the latch count reaches 0.
 *
 * Name: Utakarsh Jain
 * Date: 24/10/2026
 */

import java.util.concurrent.CountDownLatch;

class WorkerTask implements Runnable {
    private final String name;
    private final CountDownLatch latch;

    public WorkerTask(String name, CountDownLatch latch) {
        this.name = name;
        this.latch = latch;
    }

    @Override
    public void run() {
        try {
            System.out.println(name + " is working...");
            Thread.sleep(500); // simulate work
            System.out.println(name + " completed.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt(); // restore interrupted status
        } finally {
            latch.countDown(); // decrement latch count even if an exception occurs
        }
    }
}

public class CountDownLatchDemo {

    public static void main(String[] args) throws InterruptedException {
        int workerCount = 3;
        CountDownLatch latch = new CountDownLatch(workerCount); // latch starts at 3

        for (int i = 1; i <= workerCount; i++) {
            Thread t = new Thread(new WorkerTask("Worker-" + i, latch), "Worker-" + i);
            t.start(); // launch each worker thread
        }

        System.out.println("Main thread waiting for all workers to complete...");
        latch.await(); // block until countDown() has been called 3 times
        System.out.println("All workers completed. Main thread exiting.");
    }
}
