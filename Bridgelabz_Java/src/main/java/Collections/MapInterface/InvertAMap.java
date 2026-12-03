
/*
 * Invert a Map
 * Invert a Map<K, V> to produce a Map<V, K>.
 * Handle duplicate values by storing them in a list.
 * Input is taken from the user.
 *
 * Concepts: HashMap, Map, Scanner
 */

package main.java.Collections.MapInterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class InvertAMap {

    // Generic method to invert a map by swapping keys and values
    // Duplicate values are stored together in a List
    public static <K, V> Map<V, List<K>> invertMap(Map<K, V> map) {

        // Create a new HashMap to store the inverted key-value pairs
        // Original values become keys and original keys become list values
        Map<V, List<K>> invertedMap = new HashMap<>();

        // Iterate through all key-value pairs of the original map
        for (Map.Entry<K, V> entry : map.entrySet()) {

            // Get the original value, which will become the new key
            V value = entry.getValue();

            // Get the original key, which will be stored in the list
            K key = entry.getKey();

            // Check whether the value already exists in the inverted map
            // If it does not exist, create a new ArrayList
            // Then add the original key to the corresponding list
            invertedMap.computeIfAbsent(value, k -> new ArrayList<>()).add(key);
        }

        // Return the inverted map
        return invertedMap;
    }

    public static void main(String[] args) {

        // Create Scanner object to take input from the user
        Scanner scanner = new Scanner(System.in);

        // Ask the user to enter the number of key-value pairs
        System.out.print("Enter number of key-value pairs: ");
        int n = scanner.nextInt();

        // Consume the leftover newline character
        scanner.nextLine();

        // Create a HashMap to store original key-value pairs
        Map<String, Integer> map = new HashMap<>();

        // Accept keys and values from the user
        for (int i = 0; i < n; i++) {

            // Read key from the user
            System.out.print("Enter key: ");
            String key = scanner.nextLine();

            // Read integer value from the user
            System.out.print("Enter value: ");
            int value = scanner.nextInt();
            scanner.nextLine();

            // Insert the key-value pair into the original map
            map.put(key, value);
        }

        // Display the original map
        System.out.println("Original Map: " + map);

        // Call invertMap() to swap keys and values
        Map<Integer, List<String>> invertedMap = invertMap(map);

        // Display the inverted map
        System.out.println("Inverted Map: " + invertedMap);

        // Close Scanner
        scanner.close();
    }
}
