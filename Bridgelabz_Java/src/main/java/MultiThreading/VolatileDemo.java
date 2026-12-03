/*
 * Volatile Keyword Demo
 * Problem Statement:
 * Demonstrate how the volatile keyword guarantees cross-thread memory visibility
 * for a shared stop flag without needing synchronized locks.
 *
 * Approach:
 * 1. Declare a volatile boolean running = true flag in VolatileTask.
 * 2. The worker thread loops while running is true (always reading from main memory).
 * 3. After sleeping 1 second, main() calls task.stop() which sets running = false.
 * 4. Because running is volatile, the worker immediately observes the update and exits.
 *
 * Name: Utakarsh Jain
 * Date: 24/10/2026
 */

class VolatileTask implements Runnable {
    private volatile boolean running = true; // volatile ensures updates are visible across threads

    // Called from main thread to signal the worker to stop
    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        int count = 0;
        while (running) { // reads latest value of running directly from main memory
            count++;
        }
        System.out.println("Thread stopped after " + count + " iterations.");
    }
}

public class VolatileDemo {

    public static void main(String[] args) throws InterruptedException {
        VolatileTask task = new VolatileTask();
        Thread thread = new Thread(task, "VolatileThread");
        thread.start(); // start worker loop

        Thread.sleep(1000); // let worker run for 1 second
        System.out.println("Signaling thread to stop...");
        task.stop(); // update volatile flag

        thread.join(); // wait for worker thread to exit
        System.out.println("Main thread exiting.");
    }
}
