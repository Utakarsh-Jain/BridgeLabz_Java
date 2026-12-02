/*

Binary Search vs Linear Search
Objective: Compare time complexity of Binary Search (O(log N)) vs Linear Search (O(N)) on a sorted array.

*/

package main.java.java-complexity;

public class BinarySearchVsLinearSearch {

    static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        int target = 70;
        System.out.println("Linear Search index: " + linearSearch(arr, target));
        System.out.println("Binary Search index: " + binarySearch(arr, target));
        System.out.println("Linear Search: O(N), Binary Search: O(log N)");
    }
}


