/*
 * Convert File Encoding Using InputStreamReader and OutputStreamWriter
 * Problem:
 * Write a program that reads a file encoded in ISO-8859-1 using InputStreamReader
 * and writes its contents into a new file encoded in UTF-8 using OutputStreamWriter.
 *
 * Approach:
 * 1. Open FileInputStream wrapped in InputStreamReader(StandardCharsets.ISO_8859_1).
 * 2. Open FileOutputStream wrapped in OutputStreamWriter(StandardCharsets.UTF_8).
 * 3. Transfer characters using a fixed char buffer until EOF.
 *
 * Time Complexity: O(n), where n is the number of characters in the file
 * Space Complexity: O(1) (fixed buffer size)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

public class ConvertEncodingFile {

    // Function to convert a file from ISO-8859-1 to UTF-8
    public static void convertIsoToUtf8(String inputPath, String outputPath) {
        try (InputStreamReader reader = new InputStreamReader(
                new FileInputStream(inputPath), StandardCharsets.ISO_8859_1);
             OutputStreamWriter writer = new OutputStreamWriter(
                new FileOutputStream(outputPath), StandardCharsets.UTF_8)) {

            char[] buffer = new char[1024];
            int len;
            while ((len = reader.read(buffer)) != -1) {
                writer.write(buffer, 0, len); // write decoded chars in UTF-8
            }
            System.out.println("Converted file saved to: " + outputPath);
        } catch (IOException e) {
            System.err.println("Conversion failed: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        convertIsoToUtf8("input_iso.txt", "output_utf8.txt");
    }
}
