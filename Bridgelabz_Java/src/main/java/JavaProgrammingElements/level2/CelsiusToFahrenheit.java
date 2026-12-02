/*
Celsius to Fahrenheit - Temperature Conversion
Reads a temperature in Celsius and converts it to Fahrenheit.
Approach: Apply the formula (C * 9 / 5) + 32.
*/
import java.util.Scanner;
class CelsiusToFahrenheit {
    // Entry point: read Celsius and convert to Fahrenheit
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();
        // Fahrenheit = (Celsius * 9 / 5) + 32
        double fahrenheitResult = (celsius * 9 / 5) + 32;
        System.out.println("The " + celsius + " Celsius is " + fahrenheitResult + " Fahrenheit");
        sc.close();
    }
}