/*
Feet to Yards and Miles - Unit Conversion
Reads a distance in feet and converts it to yards and miles.
Approach: Divide feet by 3 to get yards, then divide yards by 1760 to get miles.
*/
import java.util.Scanner;
class FeetConversion {
    // Entry point: read distance in feet and convert to yards and miles
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter distance in feet: ");
        double distanceInFeet = sc.nextDouble();
        double feetPerYard = 3;
        double yardsPerMile = 1760;
        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;
        System.out.println("The distance in feet is " + distanceInFeet + ", in yards is " + distanceInYards + " and in miles is " + distanceInMiles);
        sc.close();
    }
}