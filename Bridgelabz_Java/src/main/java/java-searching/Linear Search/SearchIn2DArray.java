/*
 * Linear Search in an Unsorted 2D Array
 * Problem:
 * Given a 2D integer matrix (not necessarily sorted) and a target value,
 * find the row and column indices of the target using Linear Search.
 * Return {-1, -1} if the target is not found.
 *
 * Approach:
 * 1. Loop over each row r from 0 to matrix.length - 1.
 * 2. Loop over each column c from 0 to matrix[r].length - 1.
 * 3. If matrix[r][c] == target, return new int[]{r, c}.
 * 4. If no cell matches, return new int[]{-1, -1}.
 *
 * Time Complexity: O(rows * cols)
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.util.Arrays;

public class SearchIn2DArray {

    // Function to search target in a 2D matrix using linear search
    public static int[] searchMatrix(int[][] matrix, int target) {
        if (matrix == null) {
            return new int[]{-1, -1};
        }

        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                if (matrix[r][c] == target) {
                    return new int[]{r, c}; // target coordinates found
                }
            }
        }

        return new int[]{-1, -1}; // target not found
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {10, 22, 35},
            {41, 5, 19},
            {63, 78, 9}
        };
        int target = 19;

        int[] pos = searchMatrix(matrix, target);
        System.out.println("Position of " + target + ": " + Arrays.toString(pos));
    }
}
