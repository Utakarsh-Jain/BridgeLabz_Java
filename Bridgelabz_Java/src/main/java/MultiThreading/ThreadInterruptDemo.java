/*

Thread Interrupt Demo
Problem Statement: Demonstrate thread interruption to stop a long-running thread gracefully.
Approach: Use interrupt() and check interrupted status in a loop.

*/

class LongRunningTask implements Runnable {

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                if (Thread.currentThread().isInterrupted()) {
                    System.out.println("Thread interrupted, stopping gracefully.");
                    return;
                }
                System.out.println("Working... step " + i);
                Thread.sleep(500);
            }
            System.out.println("Task completed normally.");
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted during sleep.");
            Thread.currentThread().interrupt();
        }
    }
}

public class ThreadInterruptDemo {

    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(new LongRunningTask(), "Worker");
        worker.start();

        Thread.sleep(2000);
        System.out.println("Interrupting the worker thread...");
        worker.interrupt();

        worker.join();
        System.out.println("Main thread exiting.");
    }
}
