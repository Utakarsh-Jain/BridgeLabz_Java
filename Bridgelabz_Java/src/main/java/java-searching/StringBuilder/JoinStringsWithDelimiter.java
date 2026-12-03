/*
 * Join Strings with a Custom Delimiter Using StringBuilder
 * Problem:
 * Given an array of strings and a delimiter, join all strings together
 * separated by the delimiter (with no trailing delimiter) using StringBuilder.
 *
 * Approach:
 * 1. Create an empty StringBuilder.
 * 2. Loop through each index i from 0 to arr.length - 1:
 *    - Append arr[i].
 *    - If i < arr.length - 1, append the delimiter.
 * 3. Return sb.toString().
 *
 * Time Complexity: O(n), where n is total length of all strings
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class JoinStringsWithDelimiter {

    // Function to join an array of strings with a given delimiter
    public static String joinStrings(String[] arr, String delimiter) {
        if (arr == null || arr.length == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]); // append current string
            if (i < arr.length - 1) {
                sb.append(delimiter); // append delimiter only between elements
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        String[] topics = {"LinearSearch", "BinarySearch", "StringBuilder", "FileReader"};
        System.out.println("Joined: " + joinStrings(topics, " -> "));
    }
}
