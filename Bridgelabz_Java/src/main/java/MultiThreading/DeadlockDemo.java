/*
 * Deadlock Demo
 * Problem Statement:
 * Demonstrate a classic deadlock scenario where two threads acquire locks in
 * opposite order and wait indefinitely for each other's lock to be released.
 *
 * Approach:
 * 1. Create two shared objects: Resource1 and Resource2, each with synchronized methods.
 * 2. Thread-1 locks Resource1 inside methodA() and then tries to call r2.lastMethod().
 * 3. Thread-2 locks Resource2 inside methodB() and then tries to call r1.lastMethod().
 * 4. The sleep(100) ensures both threads hold their first lock simultaneously,
 *    causing circular wait (deadlock).
 *
 * Name: Utakarsh Jain
 * Date: 24/10/2026
 */

class Resource1 {
    // Acquires Resource1's intrinsic lock, then attempts to acquire Resource2's lock
    public synchronized void methodA(Resource2 r2) {
        System.out.println("Thread " + Thread.currentThread().getName() + " acquired Resource1.lock");
        try {
            Thread.sleep(100); // pause so Thread-2 acquires Resource2.lock
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        r2.lastMethod(); // blocks waiting for Resource2's lock
    }

    public synchronized void lastMethod() {
        System.out.println("Resource1.lastMethod executing");
    }
}

class Resource2 {
    // Acquires Resource2's intrinsic lock, then attempts to acquire Resource1's lock
    public synchronized void methodB(Resource1 r1) {
        System.out.println("Thread " + Thread.currentThread().getName() + " acquired Resource2.lock");
        try {
            Thread.sleep(100); // pause so Thread-1 acquires Resource1.lock
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        r1.lastMethod(); // blocks waiting for Resource1's lock
    }

    public synchronized void lastMethod() {
        System.out.println("Resource2.lastMethod executing");
    }
}

public class DeadlockDemo {

    public static void main(String[] args) {
        Resource1 r1 = new Resource1();
        Resource2 r2 = new Resource2();

        // Thread-1 locks r1 -> r2; Thread-2 locks r2 -> r1 (circular lock order)
        Thread t1 = new Thread(() -> r1.methodA(r2), "Thread-1");
        Thread t2 = new Thread(() -> r2.methodB(r1), "Thread-2");

        t1.start();
        t2.start();

        System.out.println("Deadlock may occur - threads are waiting for each other's locks.");
    }
}
