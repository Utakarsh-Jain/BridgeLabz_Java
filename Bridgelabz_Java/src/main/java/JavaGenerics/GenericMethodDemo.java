
/*
Generic Method Demo
Concepts: Generic Methods, Type Inference
Problem Statement: Create a generic method that can find the maximum of any array of Comparable objects.
*/

package main.java.JavaGenerics;

import java.util.Arrays;

public class GenericMethodDemo {

    // Generic method to find the maximum element in an array of Comparable objects
    public static <T extends Comparable<T>> T findMax(T[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        T max = array[0];
        for (T element : array) {
            if (element.compareTo(max) > 0) {
                max = element;
            }
        }
        return max;
    }

    // Generic method to swap two elements at given indices in an array
    public static <T> void swap(T[] array, int i, int j) {
        if (i < 0 || i >= array.length || j < 0 || j >= array.length) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    // Demo: finds max and swaps elements for Integer, String, and Double arrays
    public static void main(String[] args) {
        Integer[] intArray = {10, 5, 20, 15, 8};
        System.out.println("Max Integer: " + findMax(intArray));
        swap(intArray, 0, 4);
        System.out.println("After swap: " + Arrays.toString(intArray));

        String[] strArray = {"Apple", "Banana", "Cherry", "Date"};
        System.out.println("Max String: " + findMax(strArray));
        swap(strArray, 1, 3);
        System.out.println("After swap: " + Arrays.toString(strArray));

        Double[] doubleArray = {3.14, 1.41, 2.71, 0.99};
        System.out.println("Max Double: " + findMax(doubleArray));
    }
}
