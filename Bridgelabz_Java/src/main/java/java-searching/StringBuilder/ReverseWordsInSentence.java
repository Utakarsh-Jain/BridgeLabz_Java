/*
 * Reverse Words in a Sentence Using StringBuilder
 * Problem:
 * Given a sentence, reverse the order of words (not the characters inside
 * each word) and clean up extra spaces using StringBuilder.
 *
 * Approach:
 * 1. Trim leading/trailing spaces and split the sentence on "\\s+".
 * 2. Create a StringBuilder and iterate through the words array in reverse order.
 * 3. Append each word followed by a space (except after the last word).
 * 4. Return sb.toString().
 *
 * Time Complexity: O(n), where n is the length of the sentence
 * Space Complexity: O(n)
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

public class ReverseWordsInSentence {

    // Function to reverse the word order in a sentence
    public static String reverseWords(String sentence) {
        if (sentence == null || sentence.trim().isEmpty()) {
            return "";
        }

        String[] words = sentence.trim().split("\\s+"); // split into clean words
        StringBuilder sb = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]); // append word from back to front
            if (i > 0) {
                sb.append(" "); // add space between words
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        String sentence = "  Java   is   awesome  ";
        System.out.println("Original: \"" + sentence + "\"");
        System.out.println("Reversed words: \"" + reverseWords(sentence) + "\"");
    }
}
