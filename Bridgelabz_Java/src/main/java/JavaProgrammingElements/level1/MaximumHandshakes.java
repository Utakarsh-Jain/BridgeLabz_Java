/*
Maximum Handshakes - Combinatorics
Reads the number of students and finds the maximum possible handshakes between every pair.
Approach: Use the combination formula n * (n - 1) / 2.
*/
import java.util.Scanner;
class MaximumHandshakes {
    // Entry point: read student count and compute maximum handshakes
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int numberOfStudents = sc.nextInt();
        // Each pair of students shakes hands once
        int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;
        System.out.println("The maximum number of handshakes is " + handshakes);
        sc.close();
    }
}