/*
 * Allocate Minimum Number of Pages (Binary Search on Answer)
 * Problem:
 * Given an array where pages[i] is the number of pages in the ith book, and m students,
 * allocate contiguous books to each student such that every student gets at least one book
 * and the maximum number of pages assigned to any student is minimized.
 * Return -1 if allocation is not possible (m > number of books).
 *
 * Approach:
 * 1. If students > pages.length, return -1.
 * 2. Search space for the minimized maximum pages is [max(pages), sum(pages)].
 * 3. Use Binary Search on this answer range:
 *    - Check if all books can be allocated to <= m students without any student
 *      exceeding 'mid' pages.
 *    - If feasible, record 'mid' as a candidate and search smaller limits (right = mid - 1).
 *    - Otherwise, increase the limit (left = mid + 1).
 *
 * Time Complexity: O(n log(sum(pages)))
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class AllocateMinimumPages {

    // Helper function to check if books can be allocated within maxPages limit
    private static boolean canAllocate(int[] pages, int students, int maxPages) {
        int requiredStudents = 1;
        int currentSum = 0;

        for (int p : pages) {
            if (p > maxPages) {
                return false; // single book exceeds allowed maximum
            }
            if (currentSum + p > maxPages) {
                requiredStudents++; // assign next student
                currentSum = p;
                if (requiredStudents > students) {
                    return false; // more students needed than available
                }
            } else {
                currentSum += p; // keep adding to current student
            }
        }

        return true;
    }

    // Function to find the minimum possible maximum pages allocated to a student
    public static int allocatePages(int[] pages, int students) {
        if (pages == null || students <= 0 || students > pages.length) {
            return -1; // impossible to assign at least one book to each student
        }

        int low = 0;
        int high = 0;
        for (int p : pages) {
            low = Math.max(low, p); // minimum possible answer is largest single book
            high += p;              // maximum possible answer is sum of all pages
        }

        int result = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (canAllocate(pages, students, mid)) {
                result = mid;    // feasible allocation, try a smaller maximum
                high = mid - 1;
            } else {
                low = mid + 1;   // not feasible, need a larger page limit
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] pages = {12, 34, 67, 90};
        int students = 2;

        System.out.println("Minimum possible maximum pages: " + allocatePages(pages, students));
    }
}
