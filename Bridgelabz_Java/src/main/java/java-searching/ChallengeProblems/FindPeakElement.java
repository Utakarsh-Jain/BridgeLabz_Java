/*
 * Problem: Find Peak Element
 * A peak element is greater than its neighbors. Find any peak element index.
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class FindPeakElement {
    // Find peak element using linear scan
    public static int findPeak(int[] arr) {
        int n = arr.length;
        if (n == 1) return 0;
        if (arr[0] >= arr[1]) return 0;
        if (arr[n - 1] >= arr[n - 2]) return n - 1;
        for (int i = 1; i < n - 1; i++) {
            if (arr[i] >= arr[i - 1] && arr[i] >= arr[i + 1]) {
                return i; // peak found
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 20, 4, 1, 0};
        System.out.println("Peak Index: " + findPeak(arr));
    }
}