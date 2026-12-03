/*
 * Problem: Find Pair with Given Sum
 * Given an array and a target sum, find if any pair has that sum.
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.util.HashSet;

public class FindPairSum {
    // Check if pair with target sum exists
    public static boolean hasPair(int[] arr, int target) {
        HashSet<Integer> seen = new HashSet<>();
        for (int num : arr) {
            if (seen.contains(target - num)) {
                return true; // pair found
            }
            seen.add(num);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {1, 4, 45, 6, 10, 8};
        System.out.println("Pair exists: " + hasPair(arr, 16));
    }
}