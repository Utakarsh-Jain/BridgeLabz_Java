/*
 * Majority Element (Boyer-Moore Voting Algorithm)
 * Problem:
 * Given an array of size n, find the majority element — an element that appears
 * strictly more than n / 2 times. If no majority element exists, return -1.
 *
 * Approach:
 * 1. Candidate Selection (Boyer-Moore Voting):
 *    - Maintain a candidate and a count initialized to 0.
 *    - When count == 0, pick the current element as the new candidate.
 *    - Increment count if current element == candidate; otherwise decrement count.
 * 2. Verification Pass:
 *    - Count how many times the candidate actually appears in the array.
 *    - Return candidate if frequency > n / 2, else return -1.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class MajorityElement {

    // Function to find the majority element (> n/2 occurrences)
    public static int findMajorityElement(int[] arr) {
        if (arr == null || arr.length == 0) {
            return -1; // empty or null array has no majority element
        }

        int candidate = -1;
        int count = 0;

        // Phase 1: Find a potential majority candidate
        for (int num : arr) {
            if (count == 0) {
                candidate = num; // choose new candidate
                count = 1;
            } else if (num == candidate) {
                count++; // reinforce current candidate
            } else {
                count--; // cancel out with a different element
            }
        }

        // Phase 2: Verify whether the candidate truly appears > n / 2 times
        int freq = 0;
        for (int num : arr) {
            if (num == candidate) {
                freq++;
            }
        }

        return (freq > arr.length / 2) ? candidate : -1;
    }

    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 1, 2, 2};
        int result = findMajorityElement(arr);

        if (result != -1) {
            System.out.println("Majority element: " + result);
        } else {
            System.out.println("No majority element found.");
        }
    }
}
