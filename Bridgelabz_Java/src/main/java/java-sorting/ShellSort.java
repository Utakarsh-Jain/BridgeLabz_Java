/*

Shell Sort - Sort Employee Salaries
Problem Statement: Sort an array of employee salaries using Shell Sort, which is a generalization of insertion sort that allows the exchange of items that are far apart.

Hint: Start with a large gap and reduce it until the gap becomes 1.

*/

package main.java.java-sorting;

public class ShellSort {

    static void shellSort(int[] arr) {
        int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap] > temp; j -= gap) {
                    arr[j] = arr[j - gap];
                }
                arr[j] = temp;
            }
        }
    }

    static void printArray(int[] arr) {
        for (int val : arr) System.out.print(val + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] salaries = {50000, 30000, 80000, 40000, 60000, 20000, 70000};
        System.out.println("Before sorting:");
        printArray(salaries);
        shellSort(salaries);
        System.out.println("After sorting:");
        printArray(salaries);
    }
}


