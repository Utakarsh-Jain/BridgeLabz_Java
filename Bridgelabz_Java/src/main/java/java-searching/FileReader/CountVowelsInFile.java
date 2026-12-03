/*
 * Count Vowels and Consonants in a File Using FileReader
 * Problem:
 * Write a program that reads a text file character by character using FileReader
 * and counts the total number of vowels and consonants.
 *
 * Approach:
 * 1. Open the file using FileReader.
 * 2. Read each character until EOF (-1).
 * 3. Convert alphabetic characters to lowercase:
 *    - If it is 'a', 'e', 'i', 'o', or 'u', increment vowel count.
 *    - Else if it is a letter ('a'..'z'), increment consonant count.
 *
 * Time Complexity: O(n), where n is the number of characters in the file
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.FileReader;
import java.io.IOException;

public class CountVowelsInFile {

    // Function to count vowels and consonants in a file
    public static void countVowelsAndConsonants(String filePath) {
        int vowels = 0;
        int consonants = 0;

        try (FileReader reader = new FileReader(filePath)) {
            int ch;
            while ((ch = reader.read()) != -1) {
                char lower = Character.toLowerCase((char) ch); // normalize case
                if (lower >= 'a' && lower <= 'z') { // process only alphabetic characters
                    if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
                        vowels++;
                    } else {
                        consonants++;
                    }
                }
            }
            System.out.println("Vowels: " + vowels);
            System.out.println("Consonants: " + consonants);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        countVowelsAndConsonants("test.txt");
    }
}
