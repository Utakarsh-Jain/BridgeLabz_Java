/*
 * Check Palindrome Using StringBuffer
 * Problem:
 * Given a string, check whether it is a palindrome (reads the same forwards
 * and backwards, ignoring case) using StringBuffer.
 *
 * Approach:
 * 1. Normalize the string to lowercase (or keep alphanumeric characters).
 * 2. Create a StringBuffer from the normalized string and call reverse().
 * 3. Compare the original normalized string with the reversed string using equals().
 *
 * Time Complexity: O(n), where n is the length of the string
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class CheckPalindromeBuffer {

    // Function to check if a string is a palindrome using StringBuffer
    public static boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }

        String normalized = str.toLowerCase();
        String reversed = new StringBuffer(normalized).reverse().toString();
        return normalized.equals(reversed); // compare forward and reversed strings
    }

    public static void main(String[] args) {
        String word1 = "Madam";
        String word2 = "Hello";

        System.out.println(word1 + " is palindrome? " + isPalindrome(word1));
        System.out.println(word2 + " is palindrome? " + isPalindrome(word2));
    }
}
