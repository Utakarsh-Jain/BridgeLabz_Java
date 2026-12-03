/*
 * Read Console Input Line by Line Using InputStreamReader
 * Problem:
 * Write a program that uses InputStreamReader with System.in to read user input
 * from the console line by line until the user enters "exit".
 *
 * Approach:
 * 1. Wrap System.in inside an InputStreamReader to convert console bytes to characters.
 * 2. Wrap InputStreamReader in a BufferedReader for efficient line reading.
 * 3. Keep reading lines until "exit" (case-insensitive) or EOF is reached.
 *
 * Time Complexity: O(n), where n is the total characters entered
 * Space Complexity: O(L), where L is the length of the current line
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ReadConsoleInput {

    // Function to read lines from standard input until "exit"
    public static void readFromConsole() {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("Enter text lines (type 'exit' to stop):");
            String line;
            while ((line = br.readLine()) != null) {
                if (line.equalsIgnoreCase("exit")) { // stop condition
                    break;
                }
                System.out.println("You entered: " + line);
            }
        } catch (IOException e) {
            System.err.println("Error reading console input: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        readFromConsole();
    }
}
