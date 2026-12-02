/*
Divide Chocolates - Division and Modulus
Distributes a number of chocolates equally among children and reports the remainder.
Approach: Use integer division for chocolates per child and modulus for leftovers.
*/
import java.util.Scanner;
class DivideChocolates {
    // Entry point: divide chocolates among children and show remainder
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = sc.nextInt();
        System.out.print("Enter number of children: ");
        int numberOfChildren = sc.nextInt();
        // Integer division gives chocolates per child; modulus gives leftovers
        int chocolatesPerChild = numberOfChocolates / numberOfChildren;
        int remainingChocolates = numberOfChocolates % numberOfChildren;
        System.out.println("The number of chocolates each child gets is " + chocolatesPerChild
                + " and the number of remaining chocolates are " + remainingChocolates);
        sc.close();
    }
}
