/*
 * Find Second Largest Element Using Linear Search
 * Problem:
 * Given an integer array, find the second largest distinct element in a single
 * linear traversal without sorting the array. Return Integer.MIN_VALUE if it
 * does not exist.
 *
 * Approach:
 * 1. Initialize first = Integer.MIN_VALUE and second = Integer.MIN_VALUE.
 * 2. For each element num in arr:
 *    - If num > first, shift second = first and update first = num.
 *    - Else if num > second && num != first, update second = num.
 * 3. Return second.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class SecondLargestElement {

    // Function to find the second largest distinct element in one pass
    public static int findSecondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            return Integer.MIN_VALUE; // not enough elements
        }

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first; // previous largest becomes second largest
                first = num;
            } else if (num > second && num != first) {
                second = num; // update second largest (must be distinct from first)
            }
        }

        return second;
    }

    public static void main(String[] args) {
        int[] arr = {12, 35, 1, 10, 34, 1};
        int secondLargest = findSecondLargest(arr);

        if (secondLargest != Integer.MIN_VALUE) {
            System.out.println("Second largest element: " + secondLargest);
        } else {
            System.out.println("No distinct second largest element found.");
        }
    }
}
