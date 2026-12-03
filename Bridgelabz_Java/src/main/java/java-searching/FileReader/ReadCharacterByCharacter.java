/*
 * Read a File Character by Character Using FileReader
 * Problem:
 * Write a program that uses FileReader to read a text file one character
 * at a time and display each character on the console.
 *
 * Approach:
 * 1. Open the file using FileReader inside a try-with-resources block.
 * 2. Call read() in a loop until it returns -1 (end of stream).
 * 3. Cast each returned integer to char and print it.
 *
 * Time Complexity: O(n), where n is the number of characters in the file
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.FileReader;
import java.io.IOException;

public class ReadCharacterByCharacter {

    // Function to read and print a file character by character
    public static void readChars(String filePath) {
        try (FileReader reader = new FileReader(filePath)) { // open file stream
            int ch;
            while ((ch = reader.read()) != -1) { // -1 signals end of file
                System.out.print((char) ch); // cast ASCII/Unicode int to char
            }
            System.out.println();
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        readChars("test.txt"); // read from sample text file
    }
}
