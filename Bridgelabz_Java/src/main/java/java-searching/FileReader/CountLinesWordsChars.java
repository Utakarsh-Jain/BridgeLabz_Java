/*
 * Count Lines, Words, and Characters in a File Using FileReader
 * Problem:
 * Write a program that reads a text file using FileReader and calculates the
 * total number of lines, words, and characters in the file.
 *
 * Approach:
 * 1. Wrap FileReader in a BufferedReader to read line by line.
 * 2. For each line:
 *    - Increment line count.
 *    - Add line.length() to character count.
 *    - Trim and split on whitespace ("\\s+") to count words if the line is non-empty.
 * 3. Print the totals after reaching EOF.
 *
 * Time Complexity: O(n), where n is the number of characters in the file
 * Space Complexity: O(L), where L is the maximum length of a line
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CountLinesWordsChars {

    // Function to count lines, words, and characters in a file
    public static void countStats(String filePath) {
        int lines = 0;
        int words = 0;
        int chars = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines++; // increment line counter
                chars += line.length(); // count characters in current line

                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    words += trimmed.split("\\s+").length; // split by whitespace
                }
            }
            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + chars);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        countStats("test.txt");
    }
}
