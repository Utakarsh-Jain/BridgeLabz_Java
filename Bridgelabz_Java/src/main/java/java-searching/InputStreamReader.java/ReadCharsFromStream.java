/*
 * Count Letters and Digits from File Stream Using InputStreamReader
 * Problem:
 * Write a program that reads a file character by character using InputStreamReader
 * and counts how many letters and digits are present.
 *
 * Approach:
 * 1. Open FileInputStream wrapped in InputStreamReader (UTF-8).
 * 2. Call read() in a loop until it returns -1.
 * 3. Use Character.isLetter() and Character.isDigit() to classify each character.
 *
 * Time Complexity: O(n), where n is the number of characters in the stream
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class ReadCharsFromStream {

    // Function to count letters and digits using InputStreamReader
    public static void countLettersAndDigits(String filePath) {
        int letters = 0;
        int digits = 0;

        try (InputStreamReader isr = new InputStreamReader(
                new FileInputStream(filePath), StandardCharsets.UTF_8)) {
            int ch;
            while ((ch = isr.read()) != -1) { // read one decoded character at a time
                char c = (char) ch;
                if (Character.isLetter(c)) {
                    letters++;
                } else if (Character.isDigit(c)) {
                    digits++;
                }
            }
            System.out.println("Letters: " + letters);
            System.out.println("Digits: " + digits);
        } catch (IOException e) {
            System.err.println("Error reading stream: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        countLettersAndDigits("test.txt");
    }
}
