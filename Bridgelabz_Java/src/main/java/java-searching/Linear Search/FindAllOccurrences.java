/*
 * Find All Occurrences of a Target Element Using Linear Search
 * Problem:
 * Given an integer array and a target element, return a list of all indices
 * where the target appears in the array.
 *
 * Approach:
 * 1. Create an empty List<Integer> to store matching indices.
 * 2. Scan the array from index 0 to arr.length - 1.
 * 3. Whenever arr[i] == target, add index i to the list.
 * 4. Return the list of indices.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(k), where k is the number of occurrences
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.util.ArrayList;
import java.util.List;

public class FindAllOccurrences {

    // Function to collect all indices where target occurs
    public static List<Integer> findAllIndices(int[] arr, int target) {
        List<Integer> indices = new ArrayList<>();
        if (arr == null) {
            return indices;
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                indices.add(i); // record matching index
            }
        }

        return indices;
    }

    public static void main(String[] args) {
        int[] arr = {3, 8, 3, 1, 3, 9, 4};
        int target = 3;

        List<Integer> result = findAllIndices(arr, target);
        System.out.println("Indices of " + target + ": " + result);
    }
}
