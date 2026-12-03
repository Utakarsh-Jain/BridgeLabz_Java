
/*
Stream Map Demo
Concepts: Streams, map, collect, method reference
Problem Statement: Use Java Streams to transform a list of strings to uppercase and collect results.
*/

package main.java.Streams;

import java.util.List;
import java.util.stream.Collectors;

public class StreamMapDemo {

    public static void main(String[] args) {
        // Source list of lowercase names
        List<String> names = List.of("rahul", "amit", "priya", "sneha", "vikram");

        // Map: transform each name to uppercase using method reference, collect into a new list
        List<String> upperNames = names.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println("Original names: " + names);
        System.out.println("Uppercase names: " + upperNames);

        // Map: transform each name to its length, collect into a new list
        List<Integer> nameLengths = names.stream()
                .map(String::length)
                .collect(Collectors.toList());

        System.out.println("Name lengths: " + nameLengths);

        // Filter + count: count names starting with 'a' (case-insensitive)
        long countStartingWithA = names.stream()
                .filter(name -> name.startsWith("a") || name.startsWith("A"))
                .count();

        System.out.println("Names starting with 'a': " + countStartingWithA);
    }
}
