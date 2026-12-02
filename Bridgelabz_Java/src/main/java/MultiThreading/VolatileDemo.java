/*

Volatile Keyword Demo
Problem Statement: Demonstrate the volatile keyword for visibility of shared variables across threads.
Approach: Use a volatile boolean flag to signal a thread to stop.

*/

class VolatileTask implements Runnable {
    private volatile boolean running = true;

    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        int count = 0;
        while (running) {
            count++;
        }
        System.out.println("Thread stopped after " + count + " iterations.");
    }
}

public class VolatileDemo {

    public static void main(String[] args) throws InterruptedException {
        VolatileTask task = new VolatileTask();
        Thread thread = new Thread(task, "VolatileThread");
        thread.start();

        Thread.sleep(1000);
        System.out.println("Signaling thread to stop...");
        task.stop();

        thread.join();
        System.out.println("Main thread exiting.");
    }
}
