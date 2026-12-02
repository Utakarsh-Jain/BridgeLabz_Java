/*

Deadlock Demo
Problem Statement: Demonstrate a deadlock scenario where two threads wait for each other's locks indefinitely.
Approach: Use two resources with nested synchronized blocks in reverse order to create a deadlock.

*/

class Resource1 {
    public synchronized void methodA(Resource2 r2) {
        System.out.println("Thread " + Thread.currentThread().getName() + " acquired Resource1.lock");
        try { Thread.sleep(100); } catch (InterruptedException e) {}
        r2.lastMethod();
    }

    public synchronized void lastMethod() {
        System.out.println("Resource1.lastMethod executing");
    }
}

class Resource2 {
    public synchronized void methodB(Resource1 r1) {
        System.out.println("Thread " + Thread.currentThread().getName() + " acquired Resource2.lock");
        try { Thread.sleep(100); } catch (InterruptedException e) {}
        r1.lastMethod();
    }

    public synchronized void lastMethod() {
        System.out.println("Resource2.lastMethod executing");
    }
}

public class DeadlockDemo {

    public static void main(String[] args) {
        Resource1 r1 = new Resource1();
        Resource2 r2 = new Resource2();

        Thread t1 = new Thread(() -> r1.methodA(r2), "Thread-1");
        Thread t2 = new Thread(() -> r2.methodB(r1), "Thread-2");

        t1.start();
        t2.start();

        System.out.println("Deadlock may occur - threads are waiting for each other's locks.");
    }
}
