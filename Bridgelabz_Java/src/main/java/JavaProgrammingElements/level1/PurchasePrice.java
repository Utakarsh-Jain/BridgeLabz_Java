/*
Purchase Price - Arithmetic Operations
Reads unit price and quantity, then calculates the total purchase price.
Approach: Multiply unit price by quantity to get the total.
*/
import java.util.Scanner;
class PurchasePrice {
    // Entry point: read unit price and quantity, then compute total price
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter unit price: ");
        double unitPrice = sc.nextDouble();
        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();
        // Total price is unit price multiplied by quantity
        double totalPrice = unitPrice * quantity;
        System.out.println("The total purchase price is INR " + totalPrice + " if the quantity " + quantity + " and unit price is INR " + unitPrice);
        sc.close();
    }
}