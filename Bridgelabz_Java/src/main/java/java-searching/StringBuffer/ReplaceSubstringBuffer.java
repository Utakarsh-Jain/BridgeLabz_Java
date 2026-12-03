/*
 * Replace a Word or Substring Using StringBuffer
 * Problem:
 * Given a text string, a target substring, and a replacement string,
 * replace all occurrences of the target substring using StringBuffer.
 *
 * Approach:
 * 1. Initialize StringBuffer with the original text.
 * 2. Use indexOf(target, startIndex) to locate each occurrence.
 * 3. Call sb.replace(idx, idx + target.length(), replacement).
 * 4. Advance startIndex past the replaced text to avoid infinite loops.
 *
 * Time Complexity: O(n * m) in the worst case
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class ReplaceSubstringBuffer {

    // Function to replace all occurrences of target with replacement using StringBuffer
    public static String replaceAll(String text, String target, String replacement) {
        if (text == null || target == null || target.isEmpty()) {
            return text;
        }

        StringBuffer sb = new StringBuffer(text);
        int index = 0;

        while ((index = sb.indexOf(target, index)) != -1) {
            sb.replace(index, index + target.length(), replacement); // replace match
            index += replacement.length(); // move past the newly inserted text
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        String text = "Java is fun. I love Java.";
        System.out.println("Original: " + text);
        System.out.println("Modified: " + replaceAll(text, "Java", "Coding"));
    }
}
