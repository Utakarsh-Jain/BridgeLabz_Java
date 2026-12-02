/*
Simple Interest - Arithmetic Operations
Reads principal, rate, and time, then calculates simple interest.
Approach: Apply the formula (principal * rate * time) / 100.
*/
import java.util.Scanner;
class SimpleInterest {
    // Entry point: read principal, rate, and time, then compute simple interest
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal: ");
        double principal = sc.nextDouble();
        System.out.print("Enter rate of interest: ");
        double rate = sc.nextDouble();
        System.out.print("Enter time: ");
        double time = sc.nextDouble();
        // Simple interest formula: (P * R * T) / 100
        double simpleInterest =
                (principal * rate * time) / 100;
        System.out.println("The Simple Interest is "
                + simpleInterest
                + " for Principal " + principal
                + ", Rate of Interest " + rate
                + " and Time " + time);
        sc.close();
    }
}