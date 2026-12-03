/*
 * Problem: First Non-Repeating Element
 * Given an array, find the first element that does not repeat.
 *
 * Name: Utakarsh Jain
 * Date: 09/10/2026
 */

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeating {
    // Find first non-repeating element
    public static int firstNonRepeating(int[] arr) {
        Map<Integer, Integer> freq = new LinkedHashMap<>();
        for (int num : arr) freq.put(num, freq.getOrDefault(num, 0) + 1);
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            if (e.getValue() == 1) return e.getKey(); // first unique
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {9, 4, 9, 6, 7, 4};
        System.out.println("First non-repeating: " + firstNonRepeating(arr));
    }
}