/*
 * Copy File Content Using FileReader and FileWriter
 * Problem:
 * Write a program that reads text from a source file using FileReader
 * and writes it into a destination file using FileWriter.
 *
 * Approach:
 * 1. Open FileReader for the source file and FileWriter for the destination file
 *    using try-with-resources so both close automatically.
 * 2. Use a char buffer (e.g., 1024 chars) to read chunks from FileReader.
 * 3. Write only the number of characters read (charsRead) to FileWriter.
 *
 * Time Complexity: O(n), where n is the file length in characters
 * Space Complexity: O(1) (fixed buffer size)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class CopyFileContent {

    // Function to copy text from sourcePath to destPath
    public static void copyFile(String sourcePath, String destPath) {
        try (FileReader reader = new FileReader(sourcePath);
             FileWriter writer = new FileWriter(destPath)) {

            char[] buffer = new char[1024]; // fixed-size character buffer
            int charsRead;

            while ((charsRead = reader.read(buffer)) != -1) {
                writer.write(buffer, 0, charsRead); // write exact characters read
            }
            System.out.println("File copied successfully to " + destPath);
        } catch (IOException e) {
            System.err.println("Error copying file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        copyFile("source.txt", "destination.txt");
    }
}
