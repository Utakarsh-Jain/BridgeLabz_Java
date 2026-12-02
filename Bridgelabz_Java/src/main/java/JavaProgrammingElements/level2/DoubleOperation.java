/*
Double Operations - Operator Precedence
Reads three doubles and evaluates four expressions to demonstrate operator precedence.
Approach: Compute each expression directly and rely on Java's precedence rules.
*/
import java.util.Scanner;
class DoubleOperation {
    // Entry point: read a, b, c and evaluate four double expressions
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        double a = sc.nextDouble();
        System.out.print("Enter b: ");
        double b = sc.nextDouble();
        System.out.print("Enter c: ");
        double c = sc.nextDouble();
        // Each expression follows normal precedence (* / % before +)
        double operation1 = a + b * c;
        double operation2 = a * b + c;
        double operation3 = c + a / b;
        double operation4 = a % b + c;
        System.out.println("The results of Double Operations are " + operation1 + ", " + operation2 + ", " + operation3 + ", and " + operation4);
        sc.close();
    }
}