/*
 * Find the Longest Word in a File Using FileReader
 * Problem:
 * Write a program that reads a text file using FileReader and determines
 * the longest word present in the file.
 *
 * Approach:
 * 1. Open the file with FileReader wrapped in BufferedReader.
 * 2. Read each line and split it into words using non-word delimiters ("\\W+").
 * 3. Compare each word's length against the longest word found so far.
 * 4. Update the longest word whenever a longer word is encountered.
 *
 * Time Complexity: O(n), where n is the total number of characters in the file
 * Space Complexity: O(L), where L is the length of a line
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FindLongestWordInFile {

    // Function to find the longest word in a text file
    public static String findLongestWord(String filePath) {
        String longestWord = "";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] words = line.split("\\W+"); // extract alphanumeric words
                for (String word : words) {
                    if (word.length() > longestWord.length()) {
                        longestWord = word; // update longest word found
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

        return longestWord;
    }

    public static void main(String[] args) {
        String longest = findLongestWord("test.txt");
        if (!longest.isEmpty()) {
            System.out.println("Longest word: " + longest + " (length " + longest.length() + ")");
        } else {
            System.out.println("No words found or file could not be read.");
        }
    }
}
