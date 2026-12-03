/*
 * Implement Stack Using Two Queues
 * Problem:
 * Implement a Last-In-First-Out (LIFO) stack supporting push, pop, top, and
 * isEmpty operations using only standard FIFO Queue operations.
 *
 * Approach:
 * 1. Maintain two queues: q1 (active queue holding stack order) and q2 (helper).
 * 2. On push(x):
 *    - Offer x into q2.
 *    - Move all elements from q1 into q2 so x stays at the front.
 *    - Swap references of q1 and q2.
 * 3. On pop() and top(): simply poll()/peek() from the front of q1 in O(1) time.
 *
 * Time Complexity: push O(n), pop O(1), top O(1)
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 07/10/2026
 */

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueues {

    private Queue<Integer> q1;
    private Queue<Integer> q2;

    public StackUsingQueues() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }

    // Push element onto stack (newest element placed at front of q1)
    public void push(int x) {
        q2.offer(x); // enqueue new element first
        while (!q1.isEmpty()) {
            q2.offer(q1.poll()); // move older elements behind x
        }
        // Swap q1 and q2 so q1 always represents the stack
        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    // Pop the top element from the stack
    public int pop() {
        if (q1.isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return q1.poll();
    }

    // Return the top element without removing it
    public int top() {
        if (q1.isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return q1.peek();
    }

    // Check if the stack is empty
    public boolean isEmpty() {
        return q1.isEmpty();
    }

    public static void main(String[] args) {
        StackUsingQueues stack = new StackUsingQueues();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element: " + stack.top()); // 30
        System.out.println("Popped: " + stack.pop());      // 30
        System.out.println("New top: " + stack.top());     // 20
    }
}
