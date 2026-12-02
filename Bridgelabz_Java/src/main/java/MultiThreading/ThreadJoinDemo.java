/*

Thread Join Demo
Problem Statement: Demonstrate the join() method to wait for threads to complete before proceeding.
Approach: Start multiple threads and use join() to ensure the main thread waits for their completion.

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
            try { Thread.sleep(300); } catch (InterruptedException e) {}
        }
    }
}

public class ThreadJoinDemo {

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(new CountingTask("Thread-A"), "Thread-A");
        Thread t2 = new Thread(new CountingTask("Thread-B"), "Thread-B");

        t1.start();
        t2.start();

        System.out.println("Main thread waiting for child threads to complete...");
        t1.join();
        t2.join();

        System.out.println("Both threads completed. Main thread exiting.");
    }
}
