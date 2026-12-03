/*
 * Read All Lines from a File into a List Using FileReader
 * Problem:
 * Write a program that reads every line of a text file using FileReader
 * and stores them in a List<String> for further processing.
 *
 * Approach:
 * 1. Create an ArrayList<String> to hold all lines.
 * 2. Open FileReader wrapped inside BufferedReader.
 * 3. Read each line with readLine() and add it to the list until EOF.
 * 4. Return the populated list and display its contents.
 *
 * Time Complexity: O(n), where n is the total characters in the file
 * Space Complexity: O(n) to store all lines in memory
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReadFileIntoList {

    // Function to read all lines of a file into a List<String>
    public static List<String> readLines(String filePath) {
        List<String> lines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line); // append current line to list
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

        return lines;
    }

    public static void main(String[] args) {
        List<String> lines = readLines("test.txt");
        System.out.println("Total lines read: " + lines.size());
        for (int i = 0; i < lines.size(); i++) {
            System.out.println((i + 1) + ": " + lines.get(i));
        }
    }
}
