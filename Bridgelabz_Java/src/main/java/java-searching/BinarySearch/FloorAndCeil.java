/*
 * Floor and Ceil in a Sorted Array
 * Problem:
 * Given a sorted array and a target value x, find:
 * - Floor: the largest element in the array that is less than or equal to x.
 * - Ceil: the smallest element in the array that is greater than or equal to x.
 * If floor or ceil does not exist, return -1 for that value.
 *
 * Approach:
 * 1. To find Floor:
 *    - If arr[mid] <= target, record arr[mid] as a candidate and search right (left = mid + 1)
 *      to find a potentially larger valid value.
 *    - Otherwise, search left (right = mid - 1).
 * 2. To find Ceil:
 *    - If arr[mid] >= target, record arr[mid] as a candidate and search left (right = mid - 1)
 *      to find a potentially smaller valid value.
 *    - Otherwise, search right (left = mid + 1).
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class FloorAndCeil {

    // Function to find the floor of target (largest element <= target)
    public static int findFloor(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int left = 0;
        int right = arr.length - 1;
        int floor = -1; // default if no element <= target exists

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] <= target) {
                floor = arr[mid]; // potential floor found
                left = mid + 1;   // look right for a closer (larger) value <= target
            } else {
                right = mid - 1;  // arr[mid] is too large, search left
            }
        }

        return floor;
    }

    // Function to find the ceil of target (smallest element >= target)
    public static int findCeil(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return -1;
        }

        int left = 0;
        int right = arr.length - 1;
        int ceil = -1; // default if no element >= target exists

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] >= target) {
                ceil = arr[mid]; // potential ceil found
                right = mid - 1; // look left for a closer (smaller) value >= target
            } else {
                left = mid + 1;  // arr[mid] is too small, search right
            }
        }

        return ceil;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 8, 10, 10, 12, 19};
        int target = 5;

        System.out.println("Target: " + target);
        System.out.println("Floor: " + findFloor(arr, target));
        System.out.println("Ceil: " + findCeil(arr, target));
    }
}
