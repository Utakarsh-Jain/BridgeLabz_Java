/*
 * Search in a Rotated Sorted Array
 * Problem:
 * Given a rotated sorted array of distinct integers and a target value,
 * write a program using Binary Search to find the index of the target.
 * If the target is not found, return -1.
 *
 * Approach:
 * 1. Initialize left = 0 and right = arr.length - 1.
 * 2. Compute mid = left + (right - left) / 2.
 * 3. If arr[mid] == target, return mid.
 * 4. At least one half (left..mid or mid..right) is always sorted:
 *    - If arr[left] <= arr[mid], the left half is sorted.
 *      Check if target lies in [arr[left], arr[mid]); if yes, search left (right = mid - 1),
 *      otherwise search right (left = mid + 1).
 *    - Otherwise, the right half is sorted.
 *      Check if target lies in (arr[mid], arr[right]]; if yes, search right (left = mid + 1),
 *      otherwise search left (right = mid - 1).
 * 5. Return -1 if the loop finishes without finding the target.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class SearchRotatedSortedArray {

    // Function to search target in a rotated sorted array
    public static int search(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1; // handle empty or null array
        }

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2; // avoid integer overflow

            if (arr[mid] == target) {
                return mid; // target found at mid
            }

            // Check if the left half [left..mid] is sorted
            if (arr[left] <= arr[mid]) {
                // Target lies inside the sorted left half
                if (target >= arr[left] && target < arr[mid]) {
                    right = mid - 1; // discard right half
                } else {
                    left = mid + 1; // search in right half
                }
            } else {
                // Otherwise, the right half [mid..right] is sorted
                if (target > arr[mid] && target <= arr[right]) {
                    left = mid + 1; // discard left half
                } else {
                    right = mid - 1; // search in left half
                }
            }
        }

        return -1; // target not present in the array
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;

        int index = search(arr, target);
        if (index != -1) {
            System.out.println("Target " + target + " found at index: " + index);
        } else {
            System.out.println("Target " + target + " not found in the array.");
        }
    }
}
