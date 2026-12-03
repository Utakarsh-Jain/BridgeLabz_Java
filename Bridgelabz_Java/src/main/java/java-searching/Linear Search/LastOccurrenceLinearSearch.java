/*
 * Find Last Occurrence of an Element Using Linear Search
 * Problem:
 * Given an array of integers and a target element, find the index of its last
 * occurrence using Linear Search. Return -1 if the element is not present.
 *
 * Approach:
 * 1. Start iterating from the end of the array (index arr.length - 1 down to 0).
 * 2. Return the first index i where arr[i] == target (which is the last occurrence).
 * 3. If the loop completes without finding target, return -1.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class LastOccurrenceLinearSearch {

    // Function to find the last occurrence index of target
    public static int findLastOccurrence(int[] arr, int target) {
        if (arr == null) {
            return -1;
        }

        // Traverse backwards so the first match is the last occurrence
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] == target) {
                return i;
            }
        }

        return -1; // element not found
    }

    public static void main(String[] args) {
        int[] arr = {4, 7, 2, 7, 9, 7, 1};
        int target = 7;

        System.out.println("Last occurrence of " + target + " is at index: " + findLastOccurrence(arr, target));
    }
}
