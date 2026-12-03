/*
 * Group Anagrams
 * Problem:
 * Given an array of strings, group the anagrams together. Anagrams are words
 * formed by rearranging the letters of another word using all original letters once.
 *
 * Approach:
 * 1. Create a HashMap<String, List<String>> where the key is the sorted character
 *    representation of each word.
 * 2. For each word, convert it to a char array, sort it, and build the canonical key.
 * 3. Add the original word to the list mapped to that key.
 * 4. Return all grouped lists from map.values().
 *
 * Time Complexity: O(n * k log k), where n is number of words and k is max word length
 * Space Complexity: O(n * k)
 *
 * Name: Utakarsh Jain
 * Date: 08/10/2026
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {

    // Function to group anagrams using a HashMap
    public static List<List<String>> groupAnagrams(String[] words) {
        if (words == null || words.length == 0) {
            return new ArrayList<>();
        }

        Map<String, List<String>> groups = new HashMap<>();

        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars); // sorted characters form identical key for anagrams
            String key = new String(chars);

            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word); // add word to its group
        }

        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println("Grouped Anagrams: " + groupAnagrams(words));
    }
}
