/*

Array vs Linked List Access Time
Objective: Compare the time complexity of accessing an element by index in ArrayList (O(1)) vs LinkedList (O(N)).

*/

package main.java.java-complexity;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ArrayVsLinkedListAccess {

    public static void main(String[] args) {
        int size = 100000;
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        int index = size / 2;

        long start = System.nanoTime();
        arrayList.get(index);
        long arrayListTime = System.nanoTime() - start;

        start = System.nanoTime();
        linkedList.get(index);
        long linkedListTime = System.nanoTime() - start;

        System.out.println("ArrayList access time at index " + index + ": " + arrayListTime / 1000000 + "ms");
        System.out.println("LinkedList access time at index " + index + ": " + linkedListTime / 1000000 + "ms");
        System.out.println("ArrayList: O(1), LinkedList: O(N)");
    }
}


