/*
 * String Compression (Run-Length Encoding) Using StringBuilder
 * Problem:
 * Given a string, compress consecutive repeated characters into <char><count>
 * using StringBuilder (e.g., "aaabbcccc" -> "a3b2c4"). If the compressed string
 * is not strictly shorter than the original, return the original string.
 *
 * Approach:
 * 1. Initialize an empty StringBuilder and a count = 1.
 * 2. Traverse from index 0 to str.length() - 1:
 *    - If next char matches current char, increment count.
 *    - Otherwise, append current char and count to StringBuilder, and reset count = 1.
 * 3. Return the shorter of compressed and original strings.
 *
 * Time Complexity: O(n), where n is the length of the string
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class CompressStringBuilder {

    // Function to perform basic run-length compression using StringBuilder
    public static String compress(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        StringBuilder compressed = new StringBuilder();
        int count = 1;

        for (int i = 0; i < str.length(); i++) {
            // If next character is the same, keep counting
            if (i + 1 < str.length() && str.charAt(i) == str.charAt(i + 1)) {
                count++;
            } else {
                // End of current run: append char and count
                compressed.append(str.charAt(i)).append(count);
                count = 1; // reset for next character group
            }
        }

        return (compressed.length() < str.length()) ? compressed.toString() : str;
    }

    public static void main(String[] args) {
        String input1 = "aaabbbccca";
        String input2 = "abcd";

        System.out.println(input1 + " -> " + compress(input1));
        System.out.println(input2 + " -> " + compress(input2));
    }
}
