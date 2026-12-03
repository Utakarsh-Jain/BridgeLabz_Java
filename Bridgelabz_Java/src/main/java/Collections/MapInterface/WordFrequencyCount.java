
/*
 * Word Frequency Counter
 * Read text input from user and count the frequency of each word using a HashMap.
 * Ignore case and punctuation.
 * Input is taken from the user.
 */

package main.java.Collections.MapInterface;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class WordFrequencyCount {
    public static void main(String[] args) {
        // Create Scanner object to take input from the user
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter text (type 'END' on a new line to finish):");

        // StringBuilder stores multiple lines of user input
        StringBuilder textBuilder = new StringBuilder();

        // Read input line by line until the user enters END
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();

            // Stop reading input when the user enters END
            if (line.equalsIgnoreCase("END")) {
                break;
            }

            // Append each line to StringBuilder with a space
            textBuilder.append(line).append(" ");
        }

        // Convert StringBuilder content into a String
        String text = textBuilder.toString();

        // Create a HashMap to store words as keys and their frequencies as values
        Map<String, Integer> wordCount = new HashMap<>();

        // Convert text to lowercase and replace punctuation with spaces
        // This ensures that words like "Hello" and "hello" are counted together
        text = text.toLowerCase().replaceAll("[^a-z0-9\\s]", " ");

        // Split the text into individual words using whitespace
        String[] words = text.trim().split("\\s+");

        // Iterate through each word to calculate its frequency
        for (String word : words) {
            if (!word.isEmpty()) {
                // Increase the word count if it already exists,
                // otherwise initialize its frequency to 1
                wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
            }
        }

        // Display all words along with their frequencies
        System.out.println("\nWord Frequencies: " + wordCount);

        // Close the Scanner
        scanner.close();
    }
}
