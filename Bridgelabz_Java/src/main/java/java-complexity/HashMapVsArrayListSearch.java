/*

HashMap vs ArrayList Search Time
Objective: Compare searching an element in HashMap (O(1) average) vs ArrayList (O(N)).

*/

package main.java.java-complexity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMapVsArrayListSearch {

    public static void main(String[] args) {
        int size = 100000;
        List<String> arrayList = new ArrayList<>();
        Map<String, Integer> hashMap = new HashMap<>();

        for (int i = 0; i < size; i++) {
            String key = "user" + i;
            arrayList.add(key);
            hashMap.put(key, i);
        }

        String target = "user99999";

        long start = System.nanoTime();
        arrayList.contains(target);
        long arrayListTime = System.nanoTime() - start;

        start = System.nanoTime();
        hashMap.containsKey(target);
        long hashMapTime = System.nanoTime() - start;

        System.out.println("ArrayList contains time: " + arrayListTime / 1000000 + "ms");
        System.out.println("HashMap containsKey time: " + hashMapTime / 1000000 + "ms");
        System.out.println("ArrayList: O(N), HashMap: O(1) average");
    }
}


