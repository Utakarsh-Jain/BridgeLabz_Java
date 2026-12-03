
/*
 * Merge Two Maps
 * Merge two maps such that if a key exists in both, sum their values.
 * Input is taken from the user.
 *
 * Concepts: HashMap, Map, Scanner
 */

package main.java.Collections.MapInterface;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MergeTwoMaps {

    // Method to merge two maps and return the combined map
    public static Map<String, Integer> mergeMaps(Map<String, Integer> map1, Map<String, Integer> map2) {

        // Create a new HashMap containing all entries of the first map
        Map<String, Integer> mergedMap = new HashMap<>(map1);

        // Iterate through all entries of the second map
        for (Map.Entry<String, Integer> entry : map2.entrySet()) {

            // Merge values if the key already exists,
            // otherwise insert the new key with its value
            // Integer::sum adds the values when duplicate keys are found
            mergedMap.merge(entry.getKey(), entry.getValue(), Integer::sum);
        }

        // Return the final merged map
        return mergedMap;
    }

    public static void main(String[] args) {

        // Create Scanner object to take input from the user
        Scanner scanner = new Scanner(System.in);

        // Ask the user for the number of entries in the first map
        System.out.print("Enter number of entries in Map 1: ");
        int n1 = scanner.nextInt();

        // Consume the leftover newline character
        scanner.nextLine();

        // Create the first HashMap
        Map<String, Integer> map1 = new HashMap<>();

        // Accept keys and values for the first map
        for (int i = 0; i < n1; i++) {

            // Read key from the user
            System.out.print("Enter key: ");
            String key = scanner.nextLine();

            // Read value from the user
            System.out.print("Enter value: ");
            int value = scanner.nextInt();
            scanner.nextLine();

            // Insert key-value pair into the first map
            map1.put(key, value);
        }

        // Ask the user for the number of entries in the second map
        System.out.print("Enter number of entries in Map 2: ");
        int n2 = scanner.nextInt();
        scanner.nextLine();

        // Create the second HashMap
        Map<String, Integer> map2 = new HashMap<>();

        // Accept keys and values for the second map
        for (int i = 0; i < n2; i++) {

            // Read key from the user
            System.out.print("Enter key: ");
            String key = scanner.nextLine();

            // Read value from the user
            System.out.print("Enter value: ");
            int value = scanner.nextInt();
            scanner.nextLine();

            // Insert key-value pair into the second map
            map2.put(key, value);
        }

        // Display both original maps
        System.out.println("Map1: " + map1);
        System.out.println("Map2: " + map2);

        // Call mergeMaps() to combine both maps
        Map<String, Integer> mergedMap = mergeMaps(map1, map2);

        // Display the final merged map
        System.out.println("Merged Map: " + mergedMap);

        // Close Scanner
        scanner.close();
    }
}
