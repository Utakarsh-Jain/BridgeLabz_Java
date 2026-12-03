/*
 * Search Insert Position
 * Problem:
 * Given a sorted array of distinct integers and a target value, return the index
 * if the target is found. If not, return the index where it would be inserted
 * in order to keep the array sorted.
 *
 * Approach:
 * 1. Initialize left = 0 and right = arr.length - 1.
 * 2. Perform binary search to find the first index where arr[mid] >= target:
 *    - If arr[mid] == target, return mid immediately.
 *    - If arr[mid] < target, move left = mid + 1 (target belongs on the right).
 *    - If arr[mid] > target, move right = mid - 1 (target belongs on the left or at mid).
 * 3. When the loop terminates (left > right), left points to the exact insertion index.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class SearchInsertPosition {

    // Function to find the target index or its sorted insert position
    public static int searchInsert(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return 0; // insert at index 0 for an empty array
        }

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2; // middle index

            if (arr[mid] == target) {
                return mid; // exact match found
            } else if (arr[mid] < target) {
                left = mid + 1; // target must be placed after mid
            } else {
                right = mid - 1; // target must be placed before or at mid
            }
        }

        // 'left' is the smallest index where arr[left] > target (or arr.length)
        return left;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 6};

        System.out.println("Insert position for 5: " + searchInsert(arr, 5));
        System.out.println("Insert position for 2: " + searchInsert(arr, 2));
        System.out.println("Insert position for 7: " + searchInsert(arr, 7));
    }
}
