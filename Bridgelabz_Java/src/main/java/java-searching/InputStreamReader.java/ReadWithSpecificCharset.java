/*
 * Read a File with Explicit Charset Using InputStreamReader
 * Problem:
 * Write a program that reads a file using InputStreamReader configured with
 * an explicit character encoding (UTF-8) and prints the decoded text.
 *
 * Approach:
 * 1. Open a FileInputStream on the target file.
 * 2. Wrap it in InputStreamReader with StandardCharsets.UTF_8.
 * 3. Print the active encoding using isr.getEncoding(), then read lines via BufferedReader.
 *
 * Time Complexity: O(n), where n is the number of characters in the file
 * Space Complexity: O(L), where L is the longest line length
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class ReadWithSpecificCharset {

    // Function to read a UTF-8 encoded file using InputStreamReader
    public static void readUtf8File(String filePath) {
        try (FileInputStream fis = new FileInputStream(filePath);
             InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
             BufferedReader br = new BufferedReader(isr)) {

            System.out.println("Using encoding: " + isr.getEncoding());
            String line;
            while ((line = br.readLine()) != null) { // decode and read each line
                System.out.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        readUtf8File("test.txt");
    }
}
