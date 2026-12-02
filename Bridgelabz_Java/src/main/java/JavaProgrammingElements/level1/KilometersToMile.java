/*
Kilometers to Miles - Input and Unit Conversion
Reads a distance in kilometers and converts it to miles.
Approach: Divide the kilometer value by the conversion factor 1.6.
*/
import java.util.Scanner;
class KilometerToMile {
    // Entry point: read kilometers and convert to miles
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double km;
        double milesPerKm = 1.6;
        System.out.print("Enter distance in kilometers: ");
        km = sc.nextDouble();
        // Convert kilometers to miles using the given factor
        double miles = km / milesPerKm;
        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");
        sc.close();
    }
}