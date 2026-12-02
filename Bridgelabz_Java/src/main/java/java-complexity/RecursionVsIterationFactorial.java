/*

Recursion vs Iteration for Factorial
Objective: Compare recursive vs iterative implementation of factorial calculation.

*/

package main.java.java-complexity;

public class RecursionVsIterationFactorial {

    static long recursiveFactorial(int n) {
        if (n <= 1) return 1;
        return n * recursiveFactorial(n - 1);
    }

    static long iterativeFactorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        int n = 20;
        System.out.println("Recursive Factorial of " + n + ": " + recursiveFactorial(n));
        System.out.println("Iterative Factorial of " + n + ": " + iterativeFactorial(n));
        System.out.println("Both: O(N) time, Recursion uses O(N) stack space");
    }
}


