
/*
Find the Nth Element from the End
Given a singly linked list (use LinkedList), find the Nth element from the end without calculating its size.
Uses two-pointer technique with iterators.
Input is taken from the user.

Concepts: LinkedList, Iterator, Scanner
*/

package main.java.Collections.ListInterface;

import java.util.LinkedList;
import java.util.Iterator;
import java.util.Scanner;

public class NthElementFromEnd {

    // Method to find Nth element from end using two-pointer approach
    public static <E> E getNthElementFromEnd(LinkedList<E> list, int n) {
        if (list == null || n <= 0) {
            return null;
        }
        Iterator<E> first = list.iterator();
        Iterator<E> second = list.iterator();

        for (int i = 0; i < n; i++) {
            if (!first.hasNext()) {
                return null;
            }
            first.next();
        }

        while (first.hasNext()) {
            first.next();
            second.next();
        }

        return second.next();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        LinkedList<String> linkedList = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            linkedList.add(scanner.nextLine());
        }

        System.out.println("Original List: " + linkedList);

        System.out.print("Enter N (position from end): ");
        int position = scanner.nextInt();

        String result = getNthElementFromEnd(linkedList, position);

        if (result != null) {
            System.out.println("The " + position + "th element from the end is: " + result);
        } else {
            System.out.println("Invalid input or list is empty.");
        }

        scanner.close();
    }
}
