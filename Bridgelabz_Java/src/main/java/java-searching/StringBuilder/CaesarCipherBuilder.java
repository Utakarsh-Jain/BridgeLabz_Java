/*
 * Caesar Cipher Encryption Using StringBuilder
 * Problem:
 * Given a string and an integer shift key, encrypt the alphabetic characters
 * by shifting each letter forward by the key (wrapping around A-Z / a-z)
 * using StringBuilder.
 *
 * Approach:
 * 1. Normalize shift using key = ((shift % 26) + 26) % 26 to handle negative/large shifts.
 * 2. Iterate through each character:
 *    - If uppercase ('A'..'Z'), shift relative to 'A' using modulo 26.
 *    - If lowercase ('a'..'z'), shift relative to 'a' using modulo 26.
 *    - Non-alphabetic characters remain unchanged.
 * 3. Append each shifted character to a StringBuilder and return the result.
 *
 * Time Complexity: O(n), where n is the length of the string
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class CaesarCipherBuilder {

    // Function to encrypt text using Caesar Cipher
    public static String encrypt(String text, int shift) {
        if (text == null) {
            return null;
        }

        int key = ((shift % 26) + 26) % 26; // normalize shift into [0, 25]
        StringBuilder encrypted = new StringBuilder(text.length());

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                char shifted = (char) ('A' + (ch - 'A' + key) % 26);
                encrypted.append(shifted);
            } else if (ch >= 'a' && ch <= 'z') {
                char shifted = (char) ('a' + (ch - 'a' + key) % 26);
                encrypted.append(shifted);
            } else {
                encrypted.append(ch); // keep spaces/punctuation unchanged
            }
        }

        return encrypted.toString();
    }

    public static void main(String[] args) {
        String message = "Hello, BridgeLabz!";
        int shift = 3;

        String cipher = encrypt(message, shift);
        System.out.println("Original:  " + message);
        System.out.println("Encrypted: " + cipher);
    }
}
