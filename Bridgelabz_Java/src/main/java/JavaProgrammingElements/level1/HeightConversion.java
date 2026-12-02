/*
Height Conversion - Unit Conversion
Reads a height in centimeters and converts it to feet and inches.
Approach: Convert centimeters to total inches (divide by 2.54), then split into whole feet and remaining inches.
*/
import java.util.Scanner;
class HeightConversion {
    // Entry point: read height in cm and convert to feet and inches
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your height in centimeters: ");
        double heightInCm = sc.nextDouble();
        double inchesPerFoot = 12;
        double cmPerInch = 2.54;
        double totalInches = heightInCm / cmPerInch;
        // Integer part of total inches divided by 12 gives whole feet
        double feet = (int) (totalInches / inchesPerFoot);
        // Remainder after removing whole feet gives leftover inches
        double remainingInches = totalInches % inchesPerFoot;
        System.out.println("Your Height in cm is " + heightInCm + " while in feet is " + feet + " and inches is " + remainingInches);
        sc.close();
    }
}