
/*
Generic Wildcard Demo
Concepts: Wildcards, Upper Bounded Wildcards, Lower Bounded Wildcards
Problem Statement: Demonstrate upper bounded and lower bounded wildcards with generic collections.
*/

package main.java.JavaGenerics;

import java.util.ArrayList;
import java.util.List;

public class GenericWildcardDemo {

    // Upper bounded wildcard: accepts List of Number or any subclass (Integer, Double, etc.)
    public static double sumOfList(List<? extends Number> list) {
        double sum = 0.0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }

    // Lower bounded wildcard: accepts List of Integer or any superclass (Integer, Number, Object)
    public static void addIntegers(List<? super Integer> list) {
        for (int i = 1; i <= 5; i++) {
            list.add(i);
        }
    }

    public static void main(String[] args) {
        List<Integer> intList = new ArrayList<>();
        intList.add(1);
        intList.add(2);
        intList.add(3);
        System.out.println("Sum of Integer list: " + sumOfList(intList));

        List<Double> doubleList = new ArrayList<>();
        doubleList.add(1.5);
        doubleList.add(2.5);
        System.out.println("Sum of Double list: " + sumOfList(doubleList));

        List<Object> objList = new ArrayList<>();
        addIntegers(objList);
        System.out.println("Object list after adding integers: " + objList);
    }
}
