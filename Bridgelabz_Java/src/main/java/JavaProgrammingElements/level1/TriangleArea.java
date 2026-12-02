/*
Triangle Area - Input and Arithmetic
Reads the base and height of a triangle from the user and prints its area.
Approach: Apply the formula area = 0.5 * base * height.
*/
import java.util.Scanner;
class TriangleArea {
    // Entry point: read base and height, then compute the area
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base: ");
        double base = sc.nextDouble();
        System.out.print("Enter height: ");
        double height = sc.nextDouble();
        // Area of a triangle = half of base times height
        double area = 0.5 * base * height;
        System.out.println("The area of the triangle is " + area + " square units");
        sc.close();
    }
}