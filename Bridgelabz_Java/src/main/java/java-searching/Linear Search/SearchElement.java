/*
 * Basic Linear Search in an Array
 * Problem:
 * Given an unsorted integer array and a target element, write a program that
 * performs Linear Search to find the index of the target. Return -1 if not found.
 *
 * Approach:
 * 1. Traverse the array sequentially from index 0 to arr.length - 1.
 * 2. Compare each element arr[i] with target.
 * 3. If arr[i] == target, return i immediately.
 * 4. If the loop finishes without a match, return -1.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class SearchElement {

    // Function to perform linear search for a target integer
    public static int linearSearch(int[] arr, int target) {
        if (arr == null) {
            return -1; // handle null array
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i; // target found at index i
            }
        }

        return -1; // target not present in the array
    }

    public static void main(String[] args) {
        int[] arr = {14, 27, 5, 89, 32, 41};
        int target = 89;

        int index = linearSearch(arr, target);
        if (index != -1) {
            System.out.println("Element " + target + " found at index: " + index);
        } else {
            System.out.println("Element " + target + " not found.");
        }
    }
}
