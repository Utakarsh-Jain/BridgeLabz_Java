/*
 * Thread-Safe Appending Using StringBuffer
 * Problem:
 * Demonstrate the thread-safety of StringBuffer by having multiple threads
 * append characters concurrently to the same StringBuffer instance without
 * data corruption.
 *
 * Approach:
 * 1. Create a shared StringBuffer instance.
 * 2. Spawn two worker threads that each append 1000 characters to the buffer.
 * 3. Wait for both threads to finish using join().
 * 4. Verify that the final length equals 2000 (since StringBuffer methods are synchronized).
 *
 * Time Complexity: O(n), where n is total characters appended
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class ThreadSafeAppendBuffer {

    public static void main(String[] args) throws InterruptedException {
        StringBuffer sharedBuffer = new StringBuffer(); // synchronized mutable buffer

        Runnable taskA = () -> {
            for (int i = 0; i < 1000; i++) {
                sharedBuffer.append('A'); // thread-safe append
            }
        };

        Runnable taskB = () -> {
            for (int i = 0; i < 1000; i++) {
                sharedBuffer.append('B'); // thread-safe append
            }
        };

        Thread t1 = new Thread(taskA);
        Thread t2 = new Thread(taskB);

        t1.start();
        t2.start();
        t1.join(); // wait for thread 1
        t2.join(); // wait for thread 2

        System.out.println("Expected length: 2000");
        System.out.println("Actual StringBuffer length: " + sharedBuffer.length());
    }
}
