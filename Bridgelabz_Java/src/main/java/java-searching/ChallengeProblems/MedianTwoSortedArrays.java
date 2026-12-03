/*
 * Median of Two Sorted Arrays
 * Problem:
 * Given two sorted arrays nums1 and nums2 of sizes m and n respectively,
 * find and return the median of the combined sorted sequence in logarithmic time.
 *
 * Approach:
 * 1. Always perform Binary Search on the smaller array so the partition search is minimal.
 * 2. Partition both arrays such that the left half contains (m + n + 1) / 2 elements.
 * 3. Let cut1 be elements taken from nums1 and cut2 = half - cut1 from nums2.
 * 4. Check if partition is valid: left1 <= right2 and left2 <= right1.
 *    - If valid and total length is even: return (max(left1, left2) + min(right1, right2)) / 2.0.
 *    - If valid and total length is odd: return max(left1, left2).
 *    - If left1 > right2, move left (high = cut1 - 1); else move right (low = cut1 + 1).
 *
 * Time Complexity: O(log(min(m, n)))
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class MedianTwoSortedArrays {

    // Function to find median of two sorted arrays using binary search
    public static double findMedian(int[] nums1, int[] nums2) {
        // Ensure nums1 is the smaller array to minimize binary search range
        if (nums1.length > nums2.length) {
            return findMedian(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int low = 0;
        int high = m;
        int totalLeft = (m + n + 1) / 2;

        while (low <= high) {
            int cut1 = low + (high - low) / 2; // elements chosen from nums1
            int cut2 = totalLeft - cut1;       // remaining elements chosen from nums2

            // Boundary values around the partition cuts
            int left1 = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
            int left2 = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];
            int right1 = (cut1 == m) ? Integer.MAX_VALUE : nums1[cut1];
            int right2 = (cut2 == n) ? Integer.MAX_VALUE : nums2[cut2];

            // Valid partition found when all left elements <= all right elements
            if (left1 <= right2 && left2 <= right1) {
                if ((m + n) % 2 == 0) {
                    return (Math.max(left1, left2) + Math.min(right1, right2)) / 2.0;
                } else {
                    return Math.max(left1, left2);
                }
            } else if (left1 > right2) {
                high = cut1 - 1; // too many elements taken from nums1, shrink left
            } else {
                low = cut1 + 1;  // too few elements taken from nums1, expand right
            }
        }

        return 0.0;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 3};
        int[] nums2 = {2};
        System.out.println("Median (odd total): " + findMedian(nums1, nums2));

        int[] a = {1, 2};
        int[] b = {3, 4};
        System.out.println("Median (even total): " + findMedian(a, b));
    }
}
