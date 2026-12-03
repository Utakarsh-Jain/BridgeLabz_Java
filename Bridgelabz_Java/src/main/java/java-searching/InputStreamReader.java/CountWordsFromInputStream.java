/*
 * Count Words in a File Using InputStreamReader
 * Problem:
 * Write a program that reads a file through FileInputStream and InputStreamReader,
 * and counts the total number of words in the file.
 *
 * Approach:
 * 1. Open FileInputStream and wrap it with InputStreamReader (UTF-8) and BufferedReader.
 * 2. Read each line, trim whitespace, and split on "\\s+" if non-empty.
 * 3. Accumulate the total word count and print the result.
 *
 * Time Complexity: O(n), where n is the number of characters in the file
 * Space Complexity: O(L), where L is the maximum line length
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class CountWordsFromInputStream {

    // Function to count words from a file stream
    public static int countWords(String filePath) {
        int wordCount = 0;

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(filePath), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) { // ignore empty lines
                    wordCount += trimmed.split("\\s+").length;
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading stream: " + e.getMessage());
        }

        return wordCount;
    }

    public static void main(String[] args) {
        System.out.println("Total words: " + countWords("test.txt"));
    }
}
