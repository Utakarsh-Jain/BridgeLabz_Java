/*
University Fees Discount - Arithmetic Operations
Calculates the discount amount and the final fee after applying a percentage discount.
Approach: Multiply the fee by the discount percentage divided by 100, then subtract it from the fee.
*/
class UniversityFees {
    // Entry point: compute discount and final payable fee
    public static void main(String[] args) {
        double fee = 125000;
        double discountPercent = 10;
        // Discount is percentage of the total fee
        double discount = (fee * discountPercent) / 100;
        double finalFee = fee - discount;
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + finalFee);
    }
}