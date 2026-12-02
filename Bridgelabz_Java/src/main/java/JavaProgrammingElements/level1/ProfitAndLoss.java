/*
Profit and Loss - Arithmetic Operations
Calculates profit and profit percentage from a given cost price and selling price.
Approach: Profit is selling price minus cost price; percentage is profit divided by cost price times 100.
*/
class ProfitAndLoss {
    // Entry point: compute profit and profit percentage
    public static void main(String[] args) {
        double costPrice = 129;
        double sellingPrice = 191;
        // Profit is the difference between selling and cost price
        double profit = sellingPrice - costPrice;
        // Profit percentage is profit relative to the cost price
        double profitPercentage = (profit / costPrice) * 100;
        System.out.println("The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice);
        System.out.println("The Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage);
    }
}