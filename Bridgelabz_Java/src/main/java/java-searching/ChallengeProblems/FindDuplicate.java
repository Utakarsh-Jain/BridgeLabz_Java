/*
 * Problem: Find Duplicate Number
 * Given an array of n+1 integers where each integer is in range 1..n,
 * find the duplicate number.
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class FindDuplicate {
    // Find duplicate using frequency array
    public static int findDuplicate(int[] arr) {
        boolean[] seen = new boolean[arr.length + 1];
        for (int num : arr) {
            if (seen[num]) {
                return num; // duplicate found
            }
            seen[num] = true;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 2, 2};
        System.out.println("Duplicate: " + findDuplicate(arr));
    }
}