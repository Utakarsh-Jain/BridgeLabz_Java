/*

Synchronized Block Demo
Problem Statement: Demonstrate thread synchronization using synchronized blocks to prevent race conditions.
Approach: Use synchronized blocks on a shared counter to ensure only one thread updates it at a time.

*/

class SharedCounter {
    private int count = 0;
    private final Object lock = new Object();

    public void increment(String threadName) {
        synchronized (lock) {
            int temp = count;
            temp++;
            count = temp;
            System.out.println(threadName + " incremented count to: " + count);
        }
    }

    public int getCount() {
        synchronized (lock) {
            return count;
        }
    }
}

public class SynchronizedBlockDemo {

    public static void main(String[] args) throws InterruptedException {
        SharedCounter counter = new SharedCounter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                counter.increment("Thread-1");
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                counter.increment("Thread-2");
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Final count: " + counter.getCount());
    }
}
