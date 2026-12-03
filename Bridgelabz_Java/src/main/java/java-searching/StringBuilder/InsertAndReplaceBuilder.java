/*
 * Insert, Replace, and Delete Operations Using StringBuilder
 * Problem:
 * Write a program that demonstrates how to insert text, replace a substring,
 * and delete a specific character in a string using StringBuilder.
 *
 * Approach:
 * 1. Initialize a StringBuilder with a base string.
 * 2. Use insert(index, text) to add text at a specific index.
 * 3. Use replace(start, end, text) to substitute a range with new text.
 * 4. Use deleteCharAt(index) to remove a single character.
 *
 * Time Complexity: O(n), where n is the length of the StringBuilder
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class InsertAndReplaceBuilder {

    // Function demonstrating insert, replace, and deleteCharAt
    public static void demonstrateEdits(String text) {
        StringBuilder sb = new StringBuilder(text);
        System.out.println("Original: " + sb);

        sb.insert(6, "World "); // insert "World " at index 6
        System.out.println("After insert: " + sb);

        sb.replace(6, 11, "Java"); // replace "World" with "Java"
        System.out.println("After replace: " + sb);

        sb.deleteCharAt(sb.length() - 1); // remove trailing '!'
        System.out.println("After deleteCharAt: " + sb);
    }

    public static void main(String[] args) {
        demonstrateEdits("Hello !");
    }
}
