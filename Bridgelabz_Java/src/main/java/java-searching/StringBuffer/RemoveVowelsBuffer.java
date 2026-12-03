/*
 * Remove Vowels from a String Using StringBuffer
 * Problem:
 * Given an input string, remove all vowels (a, e, i, o, u in both cases)
 * using StringBuffer and return the resulting string.
 *
 * Approach:
 * 1. Create an empty StringBuffer.
 * 2. Iterate through each character of the input string.
 * 3. Check if the character is a vowel; if not, append it to the StringBuffer.
 * 4. Return sb.toString().
 *
 * Time Complexity: O(n), where n is the length of the string
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class RemoveVowelsBuffer {

    // Helper function to check whether a character is a vowel
    private static boolean isVowel(char c) {
        char lower = Character.toLowerCase(c);
        return lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u';
    }

    // Function to remove all vowels from a string using StringBuffer
    public static String removeVowels(String str) {
        if (str == null) {
            return null;
        }

        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (!isVowel(ch)) {
                sb.append(ch); // keep only non-vowel characters
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        String input = "BridgeLabz Java Searching";
        System.out.println("Original: " + input);
        System.out.println("Without vowels: " + removeVowels(input));
    }
}
