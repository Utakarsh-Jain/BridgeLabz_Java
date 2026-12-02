/*
Swap Numbers - Variable Swapping
Reads two numbers and swaps their values.
Approach: Use a temporary variable to hold one value while swapping.
*/
import java.util.Scanner;
class SwapNumbers {
    // Entry point: read two numbers and swap them using a temp variable
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number1: ");
        int number1 = sc.nextInt();
        System.out.print("Enter number2: ");
        int number2 = sc.nextInt();
        // Store number1, overwrite it with number2, then restore into number2
        int temporary = number1;
        number1 = number2;
        number2 = temporary;
        System.out.println("The swapped numbers are "
                + number1 + " and " + number2);
        sc.close();
    }
}