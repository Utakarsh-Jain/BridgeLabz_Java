/*
 * Square Root of a Number using Binary Search
 * Problem:
 * Given a non-negative integer n, compute and return the integer part of its
 * square root (floor of sqrt(n)) using Binary Search, without using built-in
 * functions like Math.sqrt().
 *
 * Approach:
 * 1. Handle base cases: if n < 0 throw an exception or return -1; if n == 0 or n == 1, return n.
 * 2. The answer lies in the search space [1, n / 2].
 * 3. Use binary search with long for mid * mid to prevent integer overflow:
 *    - If mid * mid == n, mid is the exact square root.
 *    - If mid * mid < n, store mid as a candidate answer and search right (left = mid + 1).
 *    - If mid * mid > n, search left (right = mid - 1).
 * 4. Return the largest stored candidate.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class SquareRootBinarySearch {

    // Function to find floor(sqrt(n)) using binary search
    public static int sqrt(int n) {
        if (n < 0) {
            return -1; // square root is undefined for negative integers
        }
        if (n == 0 || n == 1) {
            return n; // base cases: sqrt(0) = 0, sqrt(1) = 1
        }

        int left = 1;
        int right = n / 2;
        int ans = 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            long square = (long) mid * mid; // use long to avoid overflow when squaring

            if (square == n) {
                return mid; // exact square root found
            } else if (square < n) {
                ans = mid;       // mid is a valid candidate; try to find a larger one
                left = mid + 1;
            } else {
                right = mid - 1; // mid^2 exceeds n, search smaller values
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int n1 = 25;
        int n2 = 28;

        System.out.println("Square root of " + n1 + " (floor): " + sqrt(n1));
        System.out.println("Square root of " + n2 + " (floor): " + sqrt(n2));
    }
}
