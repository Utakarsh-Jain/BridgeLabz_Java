/*
 * Search a Word in a Text File Using FileReader
 * Problem:
 * Write a program that reads a text file using FileReader and searches for a
 * given word, printing every line number where the word appears.
 *
 * Approach:
 * 1. Wrap FileReader in a BufferedReader to read the file line by line.
 * 2. Track the current line number starting from 1.
 * 3. Split each line into words (or check case-insensitively) to see if the target word exists.
 * 4. Print matching line numbers and total matches found.
 *
 * Time Complexity: O(n), where n is the total characters in the file
 * Space Complexity: O(L), where L is the length of the longest line
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SearchWordInFile {

    // Function to search for a word in a file and print matching line numbers
    public static void searchWord(String filePath, String targetWord) {
        int lineNumber = 0;
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                String[] words = line.split("\\W+"); // split on non-word characters
                for (String word : words) {
                    if (word.equalsIgnoreCase(targetWord)) {
                        System.out.println("Found '" + targetWord + "' at line " + lineNumber);
                        found = true;
                        break; // print each matching line only once
                    }
                }
            }
            if (!found) {
                System.out.println("Word '" + targetWord + "' not found in the file.");
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        searchWord("test.txt", "java");
    }
}
