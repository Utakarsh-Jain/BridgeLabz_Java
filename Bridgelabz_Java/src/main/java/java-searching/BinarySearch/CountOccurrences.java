
/*
 * Problem: Count Occurrences in Sorted Array
 * Given a sorted array and a target, count how many times the target appears.
 * Use binary search to find first and last occurrences.
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class CountOccurrences {
    // Find first index of target
    static int first(int[] arr, int target) {
        int l = 0, r = arr.length - 1, ans = -1;
        while (l <= r) {
            int m = l + (r - l) / 2;
            if (arr[m] == target) { ans = m; r = m - 1; }
            else if (arr[m] < target) l = m + 1;
            else r = m - 1;
        }
        return ans;
    }

    // Find last index of target
    static int last(int[] arr, int target) {
        int l = 0, r = arr.length - 1, ans = -1;
        while (l <= r) {
            int m = l + (r - l) / 2;
            if (arr[m] == target) { ans = m; l = m + 1; }
            else if (arr[m] < target) l = m + 1;
            else r = m - 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 2, 3, 4, 5};
        int target = 2;
        int f = first(arr, target);
        int count = (f == -1) ? 0 : (last(arr, target) - f + 1);
        System.out.println("Count: " + count);
    }
}