/*
 * Thread Priority Demo
 * Problem Statement:
 * Demonstrate Java thread priorities (MIN_PRIORITY = 1, NORM_PRIORITY = 5,
 * MAX_PRIORITY = 10) and how priority hints are assigned to threads.
 *
 * Approach:
 * 1. Create three Runnable tasks with descriptive names.
 * 2. Wrap them in Thread objects and assign MIN_PRIORITY, NORM_PRIORITY,
 *    and MAX_PRIORITY using setPriority().
 * 3. Start all three threads and print their active priority during execution.
 *    (Note: actual scheduling order depends on the OS thread scheduler.)
 *
 * Name: Utakarsh Jain
 * Date: 24/10/2026
 */

class PriorityTask implements Runnable {
    private final String name;

    public PriorityTask(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " running (priority: "
                    + Thread.currentThread().getPriority() + ") - iteration " + i);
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

        t1.setPriority(Thread.MIN_PRIORITY);  // priority 1
        t2.setPriority(Thread.NORM_PRIORITY); // priority 5 (default)
        t3.setPriority(Thread.MAX_PRIORITY);  // priority 10

        t1.start();
        t2.start();
        t3.start();

        System.out.println("Threads started with different priorities.");
    }
}
