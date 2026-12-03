/*
 * Inspect Character Encoding of InputStreamReader
 * Problem:
 * Write a program that demonstrates how InputStreamReader reports its character
 * encoding using getEncoding() for default, UTF-8, and UTF-16 streams.
 *
 * Approach:
 * 1. Create ByteArrayInputStream instances backed by sample bytes.
 * 2. Wrap them in InputStreamReader with:
 *    - Default platform charset
 *    - StandardCharsets.UTF_8
 *    - StandardCharsets.UTF_16
 * 3. Call getEncoding() on each reader and display the canonical encoding name.
 *
 * Time Complexity: O(1)
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class CheckStreamEncoding {

    // Function to inspect encoding names returned by InputStreamReader
    public static void printEncodings() {
        byte[] sample = "Sample".getBytes(StandardCharsets.UTF_8);

        try (InputStreamReader defaultReader = new InputStreamReader(new ByteArrayInputStream(sample));
             InputStreamReader utf8Reader = new InputStreamReader(new ByteArrayInputStream(sample), StandardCharsets.UTF_8);
             InputStreamReader utf16Reader = new InputStreamReader(new ByteArrayInputStream(sample), StandardCharsets.UTF_16)) {

            System.out.println("Default InputStreamReader encoding: " + defaultReader.getEncoding());
            System.out.println("UTF-8 InputStreamReader encoding: " + utf8Reader.getEncoding());
            System.out.println("UTF-16 InputStreamReader encoding: " + utf16Reader.getEncoding());
        } catch (IOException e) {
            System.err.println("Stream error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        printEncodings();
    }
}
