/*
 * Search a Character in a String Using Linear Search
 * Problem:
 * Given a string and a target character, perform Linear Search to find the
 * index of the first occurrence of the character. Return -1 if not found.
 *
 * Approach:
 * 1. Iterate through the string from index 0 to str.length() - 1.
 * 2. Check if str.charAt(i) == target.
 * 3. Return i on the first match, or -1 if the loop completes.
 *
 * Time Complexity: O(n), where n is the length of the string
 * Space Complexity: O(1)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class SearchCharacterInString {

    // Function to find the first occurrence of a character in a string
    public static int findChar(String str, char target) {
        if (str == null) {
            return -1;
        }

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == target) {
                return i; // character found at index i
            }
        }

        return -1; // character not found
    }

    public static void main(String[] args) {
        String text = "BridgeLabz";
        char target = 'L';

        int index = findChar(text, target);
        System.out.println("Character '" + target + "' found at index: " + index);
    }
}
