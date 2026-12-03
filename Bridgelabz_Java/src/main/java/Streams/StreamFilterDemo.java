
/*
Stream Filter Demo
Concepts: Streams, filter, collect
Problem Statement: Use Java Streams to filter a list of numbers and collect even numbers.
*/

package main.java.Streams;

import java.util.List;
import java.util.stream.Collectors;

public class StreamFilterDemo {

    public static void main(String[] args) {
        // Source list of numbers from 1 to 10
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Filter: keep only even numbers, collect into a new list
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        System.out.println("Original numbers: " + numbers);
        System.out.println("Even numbers: " + evenNumbers);

        // Filter: keep only numbers greater than 5, collect into a new list
        List<Integer> numbersGreaterThanFive = numbers.stream()
                .filter(n -> n > 5)
                .collect(Collectors.toList());

        System.out.println("Numbers greater than 5: " + numbersGreaterThanFive);
    }
}
