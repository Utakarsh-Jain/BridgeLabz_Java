/*
 * Read Numbers from Console and Compute Sum Using InputStreamReader
 * Problem:
 * Write a program that reads integers from standard input using InputStreamReader
 * and BufferedReader, and prints their sum when the user enters "done".
 *
 * Approach:
 * 1. Wrap System.in in InputStreamReader and BufferedReader.
 * 2. Read each line; stop when the user types "done".
 * 3. Parse valid integer tokens using Integer.parseInt inside a try-catch block
 *    so invalid entries do not crash the program.
 *
 * Time Complexity: O(n), where n is the number of input lines
 * Space Complexity: O(L), where L is the length of a line
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SumNumbersFromStream {

    // Function to read integers from System.in and return their sum
    public static int sumInputNumbers() {
        int sum = 0;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("Enter integers one per line (type 'done' to finish):");
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.equalsIgnoreCase("done")) {
                    break; // stop reading
                }
                try {
                    sum += Integer.parseInt(line); // parse and accumulate
                } catch (NumberFormatException e) {
                    System.out.println("Invalid integer skipped: " + line);
                }
            }
        } catch (IOException e) {
            System.err.println("Input error: " + e.getMessage());
        }

        return sum;
    }

    public static void main(String[] args) {
        int total = sumInputNumbers();
        System.out.println("Total sum: " + total);
    }
}
