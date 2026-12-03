/*
 * Kth Largest Element in an Array
 * Problem:
 * Given an unsorted integer array and an integer k, find the kth largest
 * element in the array (1-indexed, i.e., k = 1 means the maximum element).
 *
 * Approach:
 * 1. Maintain a Min-Heap (PriorityQueue) of size at most k.
 * 2. Iterate through every number in the array:
 *    - Add the number to the min-heap.
 *    - If the heap size exceeds k, remove the smallest element (heap.poll()).
 * 3. After processing all elements, the root of the min-heap holds the kth largest element.
 *
 * Time Complexity: O(n log k)
 * Space Complexity: O(k)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.util.PriorityQueue;

public class KthLargestElement {

    // Function to find the kth largest element using a Min-Heap
    public static int findKthLargest(int[] arr, int k) {
        if (arr == null || k <= 0 || k > arr.length) {
            throw new IllegalArgumentException("Invalid array or value of k");
        }

        // Min-heap stores the k largest elements seen so far
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : arr) {
            minHeap.offer(num); // insert current element

            // Keep heap size capped at k by evicting the smallest element
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        // The smallest among the top k elements is the kth largest overall
        return minHeap.peek();
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, 1, 5, 6, 4};
        int k = 2;

        System.out.println(k + "th largest element: " + findKthLargest(arr, k));
    }
}
