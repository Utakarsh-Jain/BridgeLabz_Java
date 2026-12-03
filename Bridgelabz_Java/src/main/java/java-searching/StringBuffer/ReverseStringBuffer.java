/*
 * Reverse a String Using StringBuffer
 * Problem:
 * Given an input string, write a program using StringBuffer to reverse
 * the string in-place and return the reversed result.
 *
 * Approach:
 * 1. Create a StringBuffer initialized with the input string.
 * 2. Call sb.reverse() to reverse the character sequence in-place.
 * 3. Return sb.toString().
 *
 * Time Complexity: O(n), where n is the length of the string
 * Space Complexity: O(n) for the StringBuffer object
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class ReverseStringBuffer {

    // Function to reverse a string using StringBuffer
    public static String reverseString(String str) {
        if (str == null) {
            return null;
        }

        StringBuffer sb = new StringBuffer(str); // initialize mutable buffer
        sb.reverse(); // reverse characters in-place
        return sb.toString();
    }

    public static void main(String[] args) {
        String input = "BridgeLabz";
        System.out.println("Original: " + input);
        System.out.println("Reversed: " + reverseString(input));
    }
}
