
/*
 * Find Frequency of Elements
 * Given a list of strings, count the frequency of each element and return the results in a Map<String, Integer>.
 * Input is taken from the user.
 *
 * Concepts: ArrayList, HashMap, List, Map, Scanner
 */

package main.java.Collections.ListInterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class FrequencyOfElement {

    /**
     * Method to count frequency of each element in the list.
     * Uses HashMap to store element as key and its occurrence count as value.
     *
     * @param list - List of strings to count frequencies for
     * @return Map containing each unique element and its frequency count
     */
    public static Map<String, Integer> findFrequency(List<String> list) {
        // Create a HashMap to store element -> frequency mapping
        Map<String, Integer> frequencyMap = new HashMap<>();

        // Iterate over each element in the input list
        for (String element : list) {
            // getOrDefault returns current count or 0 if element not yet in map, then increment by 1
            frequencyMap.put(element, frequencyMap.getOrDefault(element, 0) + 1);
        }

        // Return the populated frequency map
        return frequencyMap;
    }

    // Main method: takes user input for list elements and displays frequency map
    public static void main(String[] args) {
        // Create Scanner object for reading user input from console
        Scanner scanner = new Scanner(System.in);

        // Prompt user for number of elements to enter
        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        // Consume the newline character left in buffer after nextInt()
        scanner.nextLine();

        // Create ArrayList to store user-entered strings
        List<String> words = new ArrayList<>();

        // Loop to read each element from user
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            words.add(scanner.nextLine()); // Read string input and add to list
        }

        // Display the original list entered by user
        System.out.println("Original List: " + words);

        // Call findFrequency method to compute frequency map
        Map<String, Integer> frequencyMap = findFrequency(words);

        // Display the frequency map showing each element and its count
        System.out.println("Frequency Map: " + frequencyMap);

        // Close scanner to release system resources
        scanner.close();
    }
}
