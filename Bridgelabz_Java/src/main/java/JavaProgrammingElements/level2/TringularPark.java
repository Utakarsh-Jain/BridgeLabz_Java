/*
Triangular Park Rounds - Geometry and Division
Reads the three sides of a triangular park and finds how many rounds complete a 5 km run.
Approach: Compute the perimeter as the sum of the sides, then divide total distance (5000 m) by it.
*/
import java.util.Scanner;
class TriangularPark {
    // Entry point: read triangle sides and compute number of rounds for 5 km
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter side1 in meters: ");
        double side1 = input.nextDouble();
        System.out.print("Enter side2 in meters: ");
        double side2 = input.nextDouble();
        System.out.print("Enter side3 in meters: ");
        double side3 = input.nextDouble();
        double perimeter = side1 + side2 + side3;
        // Total distance is 5 km expressed in meters
        double totaldistance = 5000;
        // Rounds needed = total distance divided by one perimeter
        double rounds = totaldistance / perimeter;
        System.out.println("The total number of rounds the athlete "
                + "will run is " + rounds
                + " to complete 5 km");
        input.close();
    }
}