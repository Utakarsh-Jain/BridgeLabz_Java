/*
 * Count Blank and Non-Empty Lines in a File Using FileReader
 * Problem:
 * Write a program that reads a text file using FileReader and counts how many
 * lines are blank (empty or whitespace-only) versus non-empty.
 *
 * Approach:
 * 1. Wrap FileReader in BufferedReader to read the file line by line.
 * 2. For each line, check line.trim().isEmpty():
 *    - If true, increment blankLines.
 *    - Otherwise, increment nonEmptyLines.
 * 3. Print both counts after reading the file.
 *
 * Time Complexity: O(n), where n is the total characters in the file
 * Space Complexity: O(L), where L is the maximum line length
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CheckEmptyLinesInFile {

    // Function to count blank and non-empty lines in a file
    public static void analyzeLines(String filePath) {
        int blankLines = 0;
        int nonEmptyLines = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) { // whitespace-only counts as blank
                    blankLines++;
                } else {
                    nonEmptyLines++;
                }
            }
            System.out.println("Non-empty lines: " + nonEmptyLines);
            System.out.println("Blank lines: " + blankLines);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        analyzeLines("test.txt");
    }
}
