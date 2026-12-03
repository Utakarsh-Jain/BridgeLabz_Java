/*
 * Next Greater Element Using Monotonic Stack
 * Problem:
 * Given an array of integers, find the Next Greater Element (NGE) for each
 * element — the first element to its right that is strictly greater than it.
 * If no such element exists, output -1 for that position.
 *
 * Approach:
 * 1. Initialize result array with -1 and an empty monotonic stack storing indices/values.
 * 2. Traverse the array from right to left (index n - 1 down to 0):
 *    - Pop elements from the stack while stack.peek() <= arr[i].
 *    - If stack is not empty, stack.peek() is the next greater element for arr[i].
 *    - Push arr[i] onto the stack.
 *
 * Time Complexity: O(n) (each element is pushed and popped at most once)
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 07/10/2026
 */

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class NextGreaterElement {

    // Function to find the next greater element to the right for each item
    public static int[] nextGreater(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[0];
        }

        int n = arr.length;
        int[] nge = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // maintains decreasing elements

        for (int i = n - 1; i >= 0; i--) {
            // Discard elements <= arr[i] because they cannot be NGE for arr[i] or earlier elements
            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
                stack.pop();
            }

            nge[i] = stack.isEmpty() ? -1 : stack.peek(); // top is nearest greater element
            stack.push(arr[i]); // push current element as candidate for left elements
        }

        return nge;
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 25, 7, 8};
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.println("NGE:   " + Arrays.toString(nextGreater(arr)));
    }
}
