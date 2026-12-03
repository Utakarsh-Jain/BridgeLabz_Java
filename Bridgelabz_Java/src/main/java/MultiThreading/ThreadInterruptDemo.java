/*
 * Thread Interrupt Demo
 * Problem Statement:
 * Demonstrate cooperative thread cancellation using Thread.interrupt(),
 * isInterrupted(), and InterruptedException handling.
 *
 * Approach:
 * 1. Start a worker thread executing a loop of 10 steps with Thread.sleep(500).
 * 2. Inside the loop, check Thread.currentThread().isInterrupted() to exit early.
 * 3. Catch InterruptedException (thrown if interrupted while sleeping), log it,
 *    and restore the interrupt flag via Thread.currentThread().interrupt().
 * 4. In main(), sleep 2 seconds, call worker.interrupt(), and join().
 *
 * Name: Utakarsh Jain
 * Date: 24/10/2026
 */

class LongRunningTask implements Runnable {

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                // Poll interrupt flag before doing the next unit of work
                if (Thread.currentThread().isInterrupted()) {
                    System.out.println("Thread interrupted, stopping gracefully.");
                    return;
                }
                System.out.println("Working... step " + i);
                Thread.sleep(500); // throws InterruptedException if interrupted here
            }
            System.out.println("Task completed normally.");
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted during sleep.");
            Thread.currentThread().interrupt(); // preserve interrupted status
        }
    }
}

public class ThreadInterruptDemo {

    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(new LongRunningTask(), "Worker");
        worker.start(); // start background task

        Thread.sleep(2000); // allow worker to run for ~2 seconds
        System.out.println("Interrupting the worker thread...");
        worker.interrupt(); // signal worker to stop

        worker.join(); // wait for worker to terminate cleanly
        System.out.println("Main thread exiting.");
    }
}
