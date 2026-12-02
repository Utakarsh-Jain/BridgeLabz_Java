/*
Square Side from Perimeter - Geometry
Reads the perimeter of a square and calculates the length of one side.
Approach: A square has four equal sides, so divide the perimeter by 4.
*/
import java.util.Scanner;
class SquareSide {
    // Entry point: read perimeter and compute side length
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter perimeter of square: ");
        double perimeter = sc.nextDouble();
        // Square has 4 equal sides
        double side = perimeter / 4;
        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
        sc.close();
    }
}