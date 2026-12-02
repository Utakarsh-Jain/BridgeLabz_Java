/*
Fahrenheit to Celsius - Temperature Conversion
Reads a temperature in Fahrenheit and converts it to Celsius.
Approach: Apply the formula (F - 32) * 5 / 9.
*/
import java.util.Scanner;
class FahrenheitToCelsius {
    // Entry point: read Fahrenheit and convert to Celsius
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = sc.nextDouble();
        // Celsius = (Fahrenheit - 32) * 5 / 9
        double celsiusResult = (fahrenheit - 32) * 5 / 9;
        System.out.println("The " + fahrenheit + " Fahrenheit is " + celsiusResult + " Celsius");
        sc.close();
    }
}