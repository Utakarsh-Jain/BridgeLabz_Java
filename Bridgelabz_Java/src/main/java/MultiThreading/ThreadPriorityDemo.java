/*

Thread Priority Demo
Problem Statement: Demonstrate thread priority levels and how they affect thread scheduling.
Approach: Create threads with different priorities and observe their execution order.

*/

class PriorityTask implements Runnable {
    private final String name;

    public PriorityTask(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " running (priority: " + Thread.currentThread().getPriority() + ") - iteration " + i);
        }
    }
}

public class ThreadPriorityDemo {

    public static void main(String[] args) {
        PriorityTask lowTask = new PriorityTask("Low-Priority");
        PriorityTask normalTask = new PriorityTask("Normal-Priority");
        PriorityTask highTask = new PriorityTask("High-Priority");

        Thread t1 = new Thread(lowTask);
        Thread t2 = new Thread(normalTask);
        Thread t3 = new Thread(highTask);

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
        t3.start();

        System.out.println("Threads started with different priorities.");
    }
}
