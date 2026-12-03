/*
 * Normalize Extra Spaces in a String Using StringBuilder
 * Problem:
 * Given a string with leading, trailing, and multiple consecutive spaces,
 * collapse consecutive spaces into a single space using StringBuilder.
 *
 * Approach:
 * 1. Trim or skip leading spaces.
 * 2. Track whether the previous character appended was a space.
 * 3. Append non-space characters directly; append a single space only if
 *    the previous appended character was not a space.
 * 4. Remove any trailing space if present.
 *
 * Time Complexity: O(n), where n is the length of the string
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class RemoveSpacesBuilder {

    // Function to normalize whitespace in a single pass using StringBuilder
    public static String normalizeSpaces(String str) {
        if (str == null) {
            return null;
        }

        StringBuilder sb = new StringBuilder();
        boolean prevWasSpace = true; // true initially to skip leading spaces

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isWhitespace(ch)) {
                if (!prevWasSpace) {
                    sb.append(' '); // append only one space between words
                    prevWasSpace = true;
                }
            } else {
                sb.append(ch);
                prevWasSpace = false;
            }
        }

        // Remove trailing space if one was appended at the end
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ' ') {
            sb.deleteCharAt(sb.length() - 1);
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        String messy = "   Clean   up    these   spaces   ";
        System.out.println("Before: \"" + messy + "\"");
        System.out.println("After:  \"" + normalizeSpaces(messy) + "\"");
    }
}
