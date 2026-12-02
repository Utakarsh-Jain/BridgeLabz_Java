/*
Trigonometric Functions - Math methods
Reads an angle in degrees and returns its sine, cosine and tangent.
Approach: Convert degrees to radians with Math.toRadians, then use Math.sin, Math.cos and Math.tan.
*/
import java.util.Scanner;
class Trigonometry {
    // Returns the sine, cosine and tangent of the given angle in a double array.
    public double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle); //converting the angle from degrees to radians
        double sine = Math.sin(radians); //calculating the sine of the angle
        double cosine = Math.cos(radians); //calculating the cosine of the angle
        double tangent = Math.tan(radians); //calculating the tangent of the angle
        return new double[]{sine, cosine, tangent};
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        // Reads the angle and prints the three trigonometric values.
        System.out.print("Enter angle in degrees: "); //taking the angle from user
        double angle = sc.nextDouble();
        Trigonometry obj = new Trigonometry();
        double result[] = obj.calculateTrigonometricFunctions(angle); //calling the method to calculate the trigonometric functions
        System.out.println("Sine: " + result[0]);
        System.out.println("Cosine: " + result[1]);
        System.out.println("Tangent: " + result[2]);
        sc.close();
    }
}