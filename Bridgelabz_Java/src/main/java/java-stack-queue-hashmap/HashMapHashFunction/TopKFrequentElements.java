/*
 * Top K Frequent Elements
 * Problem:
 * Given an integer array and an integer k, return the k most frequent elements.
 *
 * Approach:
 * 1. Build a frequency HashMap<Integer, Integer> counting occurrences of each number.
 * 2. Use a Min-Heap (PriorityQueue) ordered by frequency to keep only the top k entries.
 * 3. Whenever heap size exceeds k, remove the least frequent element.
 * 4. Extract all remaining keys from the heap into the result array.
 *
 * Time Complexity: O(n log k)
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 08/10/2026
 */

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class TopKFrequentElements {

    // Function to return the k most frequent elements
    public static int[] topKFrequent(int[] nums, int k) {
        if (nums == null || k <= 0) {
            return new int[0];
        }

        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1); // count frequencies
        }

        // Min-heap ordered by ascending frequency
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(freqMap.get(a), freqMap.get(b))
        );

        for (int key : freqMap.keySet()) {
            minHeap.offer(key);
            if (minHeap.size() > k) {
                minHeap.poll(); // discard element with lowest frequency
            }
        }

        int[] result = new int[Math.min(k, minHeap.size())];
        for (int i = result.length - 1; i >= 0; i--) {
            result[i] = minHeap.poll(); // populate from highest to lowest
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3, 4, 4, 4, 4};
        int k = 2;

        System.out.println("Top " + k + " frequent elements: " + Arrays.toString(topKFrequent(nums, k)));
    }
}
