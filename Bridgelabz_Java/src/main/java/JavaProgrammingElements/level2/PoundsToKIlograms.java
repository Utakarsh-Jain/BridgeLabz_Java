/*
Pounds to Kilograms - Unit Conversion
Reads a weight in pounds and converts it to kilograms.
Approach: Divide the pound value by the conversion factor 2.2.
*/
import java.util.Scanner;
class PoundsToKilograms {
    // Entry point: read weight in pounds and convert to kilograms
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter weight in pounds: ");
        double weightInPounds = sc.nextDouble();
        double kilogramsPerPound = 2.2;
        // Convert pounds to kilograms using the given factor
        double weightInKg = weightInPounds / kilogramsPerPound;
        System.out.println("The weight of the person in pound is "
                + weightInPounds + " and in kg is "
                + weightInKg);
        sc.close();
    }
}