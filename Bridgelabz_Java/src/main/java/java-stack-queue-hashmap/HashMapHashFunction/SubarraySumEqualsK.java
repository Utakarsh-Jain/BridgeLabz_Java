/*
 * Count Subarrays with Sum Equal to K
 * Problem:
 * Given an array of integers (which may include negative numbers) and an integer k,
 * find the total number of contiguous subarrays whose sum equals k.
 *
 * Approach:
 * 1. Maintain a running prefixSum and a HashMap<Integer, Integer> storing
 *    how many times each prefix sum has occurred so far.
 * 2. Initialize map.put(0, 1) to account for subarrays starting at index 0.
 * 3. For each element:
 *    - Add it to prefixSum.
 *    - If (prefixSum - k) exists in the map, add its frequency to total count.
 *    - Increment frequency of prefixSum in the map.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 08/10/2026
 */

import java.util.HashMap;
import java.util.Map;

public class SubarraySumEqualsK {

    // Function to count subarrays with sum equal to k
    public static int countSubarrays(int[] nums, int k) {
        if (nums == null) {
            return 0;
        }

        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1); // base case: empty prefix has sum 0

        int prefixSum = 0;
        int count = 0;

        for (int num : nums) {
            prefixSum += num;

            // If (prefixSum - k) appeared before, each occurrence forms a valid subarray ending here
            if (prefixCount.containsKey(prefixSum - k)) {
                count += prefixCount.get(prefixSum - k);
            }

            prefixCount.put(prefixSum, prefixCount.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, -2, 2, 1};
        int k = 3;

        System.out.println("Number of subarrays with sum " + k + ": " + countSubarrays(nums, k));
    }
}
