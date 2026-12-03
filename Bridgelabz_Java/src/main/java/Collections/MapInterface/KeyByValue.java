
/*
Find Key by Value in a Map
Given a Map<String, Integer> and a target value, find all keys that map to that value.
Input is taken from the user.

Concepts: HashMap, Map, Scanner
*/

package main.java.Collections.MapInterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class KeyByValue {

    // Method to find all keys that map to a given value
    public static List<String> findKeysByValue(Map<String, Integer> map, int targetValue) {
        List<String> keys = new ArrayList<>(); // store keys that match the target value
        for (Map.Entry<String, Integer> entry : map.entrySet()) { // iterate over map entries
            if (entry.getValue() == targetValue) { // check if value matches target
                keys.add(entry.getKey()); // add key to result list
            }
        }
        return keys;
    }

    // Main method: takes user input for map entries and target value, displays matching keys
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of entries: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter key: ");
            String key = scanner.nextLine();
            System.out.print("Enter value: ");
            int value = scanner.nextInt();
            scanner.nextLine();
            map.put(key, value);
        }

        System.out.print("Enter target value to search: ");
        int targetValue = scanner.nextInt();

        System.out.println("Original Map: " + map);
        List<String> keys = findKeysByValue(map, targetValue);
        System.out.println("Keys with value " + targetValue + ": " + keys);

        scanner.close();
    }
}
