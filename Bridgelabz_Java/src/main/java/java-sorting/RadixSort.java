/*

Radix Sort - Sort Student Roll Numbers
Problem Statement: Sort an array of student roll numbers using Radix Sort, a non-comparative integer sorting algorithm that processes digits from least significant to most significant.

Hint: Use Counting Sort as a subroutine for each digit place.

*/

package main.java.java-sorting;

public class RadixSort {

    static int getMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }
        return max;
    }

    static void countSortByDigit(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++) {
            count[(arr[i] / exp) % 10]++;
        }
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        for (int i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }

    static void radixSort(int[] arr) {
        int max = getMax(arr);
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countSortByDigit(arr, exp);
        }
    }

    static void printArray(int[] arr) {
        for (int val : arr) System.out.print(val + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] rollNumbers = {170, 45, 75, 90, 2, 802, 24, 66};
        System.out.println("Before sorting:");
        printArray(rollNumbers);
        radixSort(rollNumbers);
        System.out.println("After sorting:");
        printArray(rollNumbers);
    }
}


