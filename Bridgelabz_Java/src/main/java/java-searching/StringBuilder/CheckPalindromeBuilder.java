/*
 * Check Palindrome (Ignoring Spaces and Punctuation) Using StringBuilder
 * Problem:
 * Given a string, check if it is a palindrome after keeping only alphanumeric
 * characters and ignoring case, using StringBuilder.
 *
 * Approach:
 * 1. Iterate through the input string and append only alphanumeric characters
 *    (converted to lowercase) into a StringBuilder.
 * 2. Create a reversed copy using new StringBuilder(cleaned).reverse().
 * 3. Compare cleaned.toString() with the reversed string.
 *
 * Time Complexity: O(n), where n is the length of the input string
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class CheckPalindromeBuilder {

    // Function to check if an alphanumeric string is a palindrome
    public static boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }

        StringBuilder cleaned = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isLetterOrDigit(ch)) {
                cleaned.append(Character.toLowerCase(ch)); // normalize to lowercase
            }
        }

        String forward = cleaned.toString();
        String backward = cleaned.reverse().toString(); // reverse in-place
        return forward.equals(backward);
    }

    public static void main(String[] args) {
        String s1 = "A man, a plan, a canal: Panama";
        String s2 = "Java Programming";

        System.out.println("\"" + s1 + "\" -> " + isPalindrome(s1));
        System.out.println("\"" + s2 + "\" -> " + isPalindrome(s2));
    }
}
