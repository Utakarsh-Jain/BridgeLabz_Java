/*
Problem 11 - GCR Array Method Level 1
Write a program calculate the wind chill temperature given the temperature and wind speed
Hint => 
Write a method to calculate the wind chill temperature using the formula 
windChill = 35.74 + 0.6215 *temp + (0.4275*temp - 35.75) * windSpeed0.16 
public double calculateWindChill(double temperature, double windSpeed)

Author : <Utakarsh Jain>
* Date : 23-09-2026
Approach: Read temperature and wind speed, then apply the wind-chill formula in calculateWindChill and print the result.

*/
import java.util.Scanner;

class WindChill {
    public double calculateWindChill(double temperature, double windSpeed) {
        return 35.74 + (0.6215 * temperature) + ((0.4275 * temperature) - 35.75) * Math.pow(windSpeed, 0.16); //calculating the wind chill temperature using the formula
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        // Reads temperature and wind speed, then prints the computed wind chill.
        System.out.print("Enter temperature: ");
        double temperature = sc.nextDouble(); //taking the temperature from user
        System.out.print("Enter wind speed: ");
        double windSpeed = sc.nextDouble(); //taking the wind speed from user
        WindChill windChill = new WindChill();
        double result = windChill.calculateWindChill(temperature, windSpeed); //calling the method to calculate the wind chill temperature
        System.out.println("The wind chill temperature is: " + result); //printing the wind chill temperature
        sc.close();
    }
}