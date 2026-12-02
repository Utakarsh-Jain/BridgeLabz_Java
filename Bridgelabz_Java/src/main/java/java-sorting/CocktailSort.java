/*

Cocktail Sort - Sort Product Prices
Problem Statement: Sort an array of product prices using Cocktail Sort (Bidirectional Bubble Sort), which traverses the array in both directions alternately.

Hint: Move largest element to the end in forward pass and smallest to the beginning in backward pass.

*/

package main.java.java-sorting;

public class CocktailSort {

    static void cocktailSort(int[] arr) {
        boolean swapped = true;
        int start = 0;
        int end = arr.length - 1;

        while (swapped) {
            swapped = false;
            for (int i = start; i < end; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
            swapped = false;
            end--;
            for (int i = end - 1; i >= start; i--) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    swapped = true;
                }
            }
            start++;
        }
    }

    static void printArray(int[] arr) {
        for (int val : arr) System.out.print(val + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] prices = {1200, 450, 3000, 750, 1500, 900, 2000};
        System.out.println("Before sorting:");
        printArray(prices);
        cocktailSort(prices);
        System.out.println("After sorting:");
        printArray(prices);
    }
}


