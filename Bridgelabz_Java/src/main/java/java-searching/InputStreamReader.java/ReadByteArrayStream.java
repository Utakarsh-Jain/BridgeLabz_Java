/*
 * Convert Byte Array to Characters Using InputStreamReader
 * Problem:
 * Write a program that takes a raw byte array representing UTF-8 text and converts
 * it into readable characters using ByteArrayInputStream and InputStreamReader.
 *
 * Approach:
 * 1. Wrap the byte[] inside a ByteArrayInputStream.
 * 2. Wrap the ByteArrayInputStream in an InputStreamReader with UTF-8 encoding.
 * 3. Read characters with BufferedReader and print the decoded text.
 *
 * Time Complexity: O(n), where n is the number of bytes
 * Space Complexity: O(n) for storing the decoded string
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class ReadByteArrayStream {

    // Function to decode a byte array into text via InputStreamReader
    public static String decodeBytes(byte[] data) {
        StringBuilder result = new StringBuilder();

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new ByteArrayInputStream(data), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (result.length() > 0) {
                    result.append(System.lineSeparator());
                }
                result.append(line); // append decoded line
            }
        } catch (IOException e) {
            System.err.println("Error decoding bytes: " + e.getMessage());
        }

        return result.toString();
    }

    public static void main(String[] args) {
        byte[] sampleBytes = "Hello InputStreamReader!\nUTF-8 Byte Stream.".getBytes(StandardCharsets.UTF_8);
        System.out.println(decodeBytes(sampleBytes));
    }
}
