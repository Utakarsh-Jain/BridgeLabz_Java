/*
 * Count Frequency of Target Element Using Linear Search
 * Problem:
 * Given an array of integers and a target value, count how many times the
 * target value appears in the array using Linear Search.
 *
 * Approach:
 * 1. Initialize count = 0.
 * 2. Scan each element in the array from start to end.
 * 3. Whenever arr[i] == target, increment count.
 * 4. Return count.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class CountElementFrequency {

    // Function to count occurrences of target in the array
    public static int countOccurrences(int[] arr, int target) {
        if (arr == null) {
            return 0;
        }

        int count = 0;
        for (int num : arr) {
            if (num == target) {
                count++; // match found, increment counter
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 5, 8, 5, 9, 1};
        int target = 5;

        System.out.println("Frequency of " + target + ": " + countOccurrences(arr, target));
    }
}
