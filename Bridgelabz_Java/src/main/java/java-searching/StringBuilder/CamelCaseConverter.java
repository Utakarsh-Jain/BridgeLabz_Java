/*
 * Convert a Phrase to camelCase Using StringBuilder
 * Problem:
 * Given a string with words separated by spaces, underscores, or hyphens,
 * convert it into camelCase format using StringBuilder.
 *
 * Approach:
 * 1. Create a StringBuilder and track a boolean flag capitalizeNext = false.
 * 2. Traverse each character in the input:
 *    - If it is a separator (' ', '_', '-'), set capitalizeNext = true (if builder is non-empty).
 *    - Otherwise, append uppercase if capitalizeNext is true, else lowercase, and reset flag.
 * 3. Return sb.toString().
 *
 * Time Complexity: O(n), where n is the length of the string
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class CamelCaseConverter {

    // Function to convert a separated phrase to camelCase
    public static String toCamelCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }

        StringBuilder sb = new StringBuilder();
        boolean capitalizeNext = false;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == ' ' || ch == '_' || ch == '-') {
                if (sb.length() > 0) {
                    capitalizeNext = true; // next letter starts a new word
                }
            } else if (capitalizeNext) {
                sb.append(Character.toUpperCase(ch)); // capitalize first letter of word
                capitalizeNext = false;
            } else {
                sb.append(Character.toLowerCase(ch)); // keep remaining letters lowercase
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        String phrase = "binary_search_in_java";
        System.out.println("Original: " + phrase);
        System.out.println("camelCase: " + toCamelCase(phrase));
    }
}
