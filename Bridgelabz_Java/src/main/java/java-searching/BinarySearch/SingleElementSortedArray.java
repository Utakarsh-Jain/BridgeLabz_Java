/*
 * Single Element in a Sorted Array
 * Problem:
 * Given a sorted array consisting of only integers where every element appears
 * exactly twice, except for one element which appears exactly once.
 * Find and return this single element using Binary Search.
 *
 * Approach:
 * 1. Before the single element, pairs start at even indices (0, 2, 4, ...) and end at odd indices.
 * 2. After the single element, this parity flips: pairs start at odd indices and end at even indices.
 * 3. Initialize left = 0 and right = arr.length - 1.
 * 4. While left < right:
 *    - Compute mid = left + (right - left) / 2.
 *    - Force mid to be even (if mid is odd, decrement mid by 1) so we always compare a pair's start.
 *    - If arr[mid] == arr[mid + 1], the single element must be to the right -> left = mid + 2.
 *    - Otherwise, the pair order is already broken -> single element is at mid or to the left -> right = mid.
 * 5. When left == right, arr[left] is the unique element.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class SingleElementSortedArray {

    // Function to find the single non-duplicate element in a sorted array
    public static int findSingleElement(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1; // handle invalid/empty input
        }

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            // Ensure mid is even so we compare index (even, even + 1)
            if (mid % 2 == 1) {
                mid--;
            }

            // If pair is intact, single element lies after this pair
            if (arr[mid] == arr[mid + 1]) {
                left = mid + 2;
            } else {
                // Pair is disrupted, so single element is at mid or on the left side
                right = mid;
            }
        }

        return arr[left]; // left converges to the single element
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 3, 3, 4, 4, 8, 8};

        System.out.println("Single non-duplicate element: " + findSingleElement(arr));
    }
}
