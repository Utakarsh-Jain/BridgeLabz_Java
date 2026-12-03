
/*
 * Find the Key with the Highest Value
 * Given a Map<String, Integer>, find the key with the maximum value.
 * Input is taken from the user.
 *
 * Concepts: HashMap, Map, Scanner
 */

package main.java.Collections.MapInterface;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class KeyWithHighestValue {

    // Method to find and return the key having the highest value
    public static String findKeyWithHighestValue(Map<String, Integer> map) {

        // Initialize key as null to store the key with the maximum value
        String key = null;

        // Initialize maxValue with the smallest possible integer value
        int maxValue = Integer.MIN_VALUE;

        // Iterate through all key-value pairs in the map
        for (Map.Entry<String, Integer> entry : map.entrySet()) {

            // Check if the current value is greater than the maximum value
            if (entry.getValue() > maxValue) {

                // Update the maximum value
                maxValue = entry.getValue();

                // Store the corresponding key
                key = entry.getKey();
            }
        }

        // Return the key having the highest value
        return key;
    }

    public static void main(String[] args) {

        // Create Scanner object to take input from the user
        Scanner scanner = new Scanner(System.in);

        // Ask the user to enter the number of key-value pairs
        System.out.print("Enter number of entries: ");
        int n = scanner.nextInt();

        // Consume the leftover newline character
        scanner.nextLine();

        // Create a HashMap to store keys and their integer values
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

            // Insert the key-value pair into the HashMap
            map.put(key, value);
        }

        // Display the original map
        System.out.println("Original Map: " + map);

        // Call method to find the key with the highest value
        String key = findKeyWithHighestValue(map);

        // Display the result
        System.out.println("Key with highest value: " + key);

        // Close Scanner
        scanner.close();
    }
}
