/*

CountDownLatch Demo
Problem Statement: Demonstrate CountDownLatch to coordinate threads so the main thread waits until all workers finish.
Approach: Use CountDownLatch with a count equal to the number of worker threads.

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
            Thread.sleep(500);
            System.out.println(name + " completed.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            latch.countDown();
        }
    }
}

public class CountDownLatchDemo {

    public static void main(String[] args) throws InterruptedException {
        int workerCount = 3;
        CountDownLatch latch = new CountDownLatch(workerCount);

        for (int i = 1; i <= workerCount; i++) {
            Thread t = new Thread(new WorkerTask("Worker-" + i, latch), "Worker-" + i);
            t.start();
        }

        System.out.println("Main thread waiting for all workers to complete...");
        latch.await();
        System.out.println("All workers completed. Main thread exiting.");
    }
}
