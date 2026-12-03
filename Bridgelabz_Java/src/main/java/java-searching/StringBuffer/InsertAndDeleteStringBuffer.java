/*
 * Insert and Delete Substrings Using StringBuffer
 * Problem:
 * Write a program that demonstrates inserting a substring at a specific index
 * and deleting a range of characters using StringBuffer.
 *
 * Approach:
 * 1. Initialize a StringBuffer with an initial sentence.
 * 2. Use insert(offset, str) to insert text at the desired position.
 * 3. Use delete(start, end) to remove characters from start (inclusive) to end (exclusive).
 *
 * Time Complexity: O(n), where n is the length of the buffer
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class InsertAndDeleteStringBuffer {

    // Function demonstrating insert and delete operations on StringBuffer
    public static void modifyText(String initialText) {
        StringBuffer sb = new StringBuffer(initialText);
        System.out.println("Initial: " + sb);

        sb.insert(5, " Java"); // insert " Java" at index 5
        System.out.println("After insert: " + sb);

        sb.delete(5, 10); // remove characters from index 5 to 9
        System.out.println("After delete: " + sb);
    }

    public static void main(String[] args) {
        modifyText("Hello World");
    }
}
