/*
 * Thread Join Demo
 * Problem Statement:
 * Demonstrate Thread.join() to ensure the main thread waits for child threads
 * to finish execution before continuing.
 *
 * Approach:
 * 1. Create two threads (Thread-A and Thread-B) running CountingTask.
 * 2. Start both threads concurrently.
 * 3. Call t1.join() and t2.join() in main() so the final message prints only
 *    after both child threads complete.
 *
 * Name: Utakarsh Jain
 * Date: 24/10/2026
 */

class CountingTask implements Runnable {
    private final String name;

    public CountingTask(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + ": " + i);
            try {
                Thread.sleep(300); // simulate work delay between counts
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // restore interrupt status
            }
        }
    }
}

public class ThreadJoinDemo {

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new CountingTask("Thread-A"), "Thread-A");
        Thread t2 = new Thread(new CountingTask("Thread-B"), "Thread-B");

        t1.start(); // begin Thread-A
        t2.start(); // begin Thread-B

        System.out.println("Main thread waiting for child threads to complete...");
        t1.join(); // wait until Thread-A terminates
        t2.join(); // wait until Thread-B terminates

        System.out.println("Both threads completed. Main thread exiting.");
    }
}
