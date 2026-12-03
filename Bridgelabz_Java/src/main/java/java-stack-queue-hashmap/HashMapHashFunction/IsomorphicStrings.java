/*
 * Isomorphic Strings
 * Problem:
 * Given two strings s and t, determine if they are isomorphic. Two strings are
 * isomorphic if the characters in s can be replaced to get t, with a one-to-one
 * (bijective) mapping preserving character order.
 *
 * Approach:
 * 1. If s and t have different lengths, return false immediately.
 * 2. Use two HashMaps: sToT (maps char in s -> char in t) and tToS (maps char in t -> char in s).
 * 3. For each position i:
 *    - If sToT already maps s[i] to something other than t[i], return false.
 *    - If tToS already maps t[i] to something other than s[i], return false.
 *    - Otherwise record both mappings.
 * 4. Return true if the entire pass succeeds.
 *
 * Time Complexity: O(n), where n is the length of the strings
 * Space Complexity: O(k), where k is the number of distinct characters
 *
 * Name: Utakarsh Jain
 * Date: 08/10/2026
 */

import java.util.HashMap;
import java.util.Map;

public class IsomorphicStrings {

    // Function to check if two strings are isomorphic
    public static boolean areIsomorphic(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }

        Map<Character, Character> sToT = new HashMap<>();
        Map<Character, Character> tToS = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            // Verify forward mapping consistency
            if (sToT.containsKey(c1) && sToT.get(c1) != c2) {
                return false;
            }
            // Verify reverse mapping consistency (no two chars map to same target)
            if (tToS.containsKey(c2) && tToS.get(c2) != c1) {
                return false;
            }

            sToT.put(c1, c2);
            tToS.put(c2, c1);
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("egg & add -> " + areIsomorphic("egg", "add"));
        System.out.println("foo & bar -> " + areIsomorphic("foo", "bar"));
        System.out.println("paper & title -> " + areIsomorphic("paper", "title"));
    }
}
