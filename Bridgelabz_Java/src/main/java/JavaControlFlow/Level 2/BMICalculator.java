import java.util.Scanner;
/*
Problem 7 - GCR Control Flow Level 2
Create a program to find the BMI of a person
Hint => 
Take user input in double for the weight (in kg) of the person and height (in cm) for the person and store it in the corresponding variable.
Use the formula BMI = weight / (height * height). Note unit is kg/m^2. For this convert cm to meter
Use the table to determine the weight status of the person

Approach: Read weight and height in centimeters, convert height to meters, and classify the computed BMI.
 * Author : <Utakarsh Jain>
Date : 21-09-2026
*/
class BMICalculator {
    // Reads weight and height, computes BMI, and prints the weight status.
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter weight in kg:");
        double weight = sc.nextDouble();
        System.out.print("Enter height in cm:");
        double heightInCm = sc.nextDouble();
        // Convert height from centimeters to meters for the BMI formula.
        double heightInMeter = heightInCm / 100;
        // BMI = weight / height squared, with height in meters.
        double bmi = weight / (heightInMeter * heightInMeter);
        String status;
        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi < 25) {
            status = "Normal weight";
        } else if (bmi < 30) {
            status = "Overweight";
        } else {
            status = "Obese";
        }
        System.out.println("BMI is" + bmi);
        System.out.println("Weight status:" + status);
        sc.close();
    }
}
