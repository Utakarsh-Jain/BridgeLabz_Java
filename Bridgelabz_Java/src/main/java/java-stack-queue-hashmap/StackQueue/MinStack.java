/*
 * Min Stack (O(1) Minimum Retrieval)
 * Problem:
 * Design a stack data structure that supports push(x), pop(), top(), and
 * getMin() (retrieving the minimum element in the stack) all in O(1) time.
 *
 * Approach:
 * 1. Maintain two stacks: mainStack (all elements) and minStack (current minimums).
 * 2. On push(val): push val onto mainStack, and push val onto minStack if
 *    minStack is empty or val <= minStack.peek().
 * 3. On pop(): pop from mainStack; if the popped value equals minStack.peek(),
 *    also pop from minStack.
 * 4. getMin() simply returns minStack.peek() in O(1) time.
 *
 * Time Complexity: O(1) for push, pop, top, and getMin
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 07/10/2026
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class MinStack {

    private final Deque<Integer> mainStack;
    private final Deque<Integer> minStack;

    public MinStack() {
        mainStack = new ArrayDeque<>();
        minStack = new ArrayDeque<>();
    }

    // Push element onto stack and update minimum tracker
    public void push(int val) {
        mainStack.push(val);
        if (minStack.isEmpty() || val <= minStack.peek()) {
            minStack.push(val); // record new minimum
        }
    }

    // Remove top element from stack
    public int pop() {
        if (mainStack.isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        int removed = mainStack.pop();
        if (removed == minStack.peek()) {
            minStack.pop(); // keep minStack synchronized
        }
        return removed;
    }

    // Return top element without removing
    public int top() {
        if (mainStack.isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return mainStack.peek();
    }

    // Return minimum element in O(1) time
    public int getMin() {
        if (minStack.isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return minStack.peek();
    }

    public static void main(String[] args) {
        MinStack stack = new MinStack();
        stack.push(5);
        stack.push(2);
        stack.push(8);
        stack.push(1);

        System.out.println("Current Min: " + stack.getMin()); // 1
        stack.pop();
        System.out.println("Top after pop: " + stack.top());  // 8
        System.out.println("Min after pop: " + stack.getMin()); // 2
    }
}
