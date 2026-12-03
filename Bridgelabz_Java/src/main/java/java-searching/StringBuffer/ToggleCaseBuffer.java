/*
 * Toggle Case of Characters Using StringBuffer
 * Problem:
 * Given a string containing mixed-case letters, convert uppercase letters to
 * lowercase and lowercase letters to uppercase using StringBuffer.
 *
 * Approach:
 * 1. Create a StringBuffer initialized with the input string.
 * 2. Iterate over every index i from 0 to sb.length() - 1:
 *    - If sb.charAt(i) is uppercase, replace it via setCharAt(i, toLowerCase).
 *    - If sb.charAt(i) is lowercase, replace it via setCharAt(i, toUpperCase).
 * 3. Return sb.toString().
 *
 * Time Complexity: O(n), where n is the length of the string
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class ToggleCaseBuffer {

    // Function to toggle case of each character in-place using StringBuffer
    public static String toggleCase(String str) {
        if (str == null) {
            return null;
        }

        StringBuffer sb = new StringBuffer(str);
        for (int i = 0; i < sb.length(); i++) {
            char ch = sb.charAt(i);
            if (Character.isUpperCase(ch)) {
                sb.setCharAt(i, Character.toLowerCase(ch)); // upper -> lower
            } else if (Character.isLowerCase(ch)) {
                sb.setCharAt(i, Character.toUpperCase(ch)); // lower -> upper
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        String input = "Hello BridgeLabz 2026!";
        System.out.println("Original: " + input);
        System.out.println("Toggled:  " + toggleCase(input));
    }
}
