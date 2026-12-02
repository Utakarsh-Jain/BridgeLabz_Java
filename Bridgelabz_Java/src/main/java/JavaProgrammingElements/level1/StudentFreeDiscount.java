/*
Student Fee Discount - Input and Arithmetic
Reads a student's fee and discount percentage, then prints the discount and final fee.
Approach: Compute discount as fee * percent / 100 and subtract it from the fee.
*/
import java.util.Scanner;
class StudentFeeDiscount {
    // Entry point: read fee and discount percent, then compute final fee
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student fee: ");
        double fee = sc.nextDouble();
        System.out.print("Enter discount percentage: ");
        double discountPercent = sc.nextDouble();
        // Discount is percentage of the fee
        double discount = (fee * discountPercent) / 100;
        double finalFee = fee - discount;
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + finalFee);
        sc.close();
    }
}