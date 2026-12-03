/*
 * Find Minimum and Maximum Element Using Linear Search
 * Problem:
 * Given an integer array, find both the minimum and maximum elements in a
 * single linear pass.
 *
 * Approach:
 * 1. Initialize min and max with arr[0].
 * 2. Iterate from index 1 to arr.length - 1:
 *    - If arr[i] < min, update min = arr[i].
 *    - If arr[i] > max, update max = arr[i].
 * 3. Return or print both min and max.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class MinMaxLinearSearch {

    // Function to find minimum and maximum elements in a single pass
    public static int[] findMinMax(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be empty or null");
        }

        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i]; // found smaller element
            }
            if (arr[i] > max) {
                max = arr[i]; // found larger element
            }
        }

        return new int[]{min, max};
    }

    public static void main(String[] args) {
        int[] arr = {12, 45, 7, 89, 3, 24};
        int[] result = findMinMax(arr);

        System.out.println("Minimum element: " + result[0]);
        System.out.println("Maximum element: " + result[1]);
    }
}
