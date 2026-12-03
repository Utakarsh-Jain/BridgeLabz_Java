
/*
Problem 3: Dynamic Product Discount Engine
Industry: E-Commerce
Difficulty: Easy
Functional concepts: Function, UnaryOperator, BinaryOperator, BiFunction
Scenario: An e-commerce company wants to introduce a dynamic discount engine during its festive sales.
All inputs are taken from the user.
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

// Data model: Product ID, name, category, original price, customer membership (REGULAR / SILVER / GOLD / PLATINUM)
class Product {
    private final String productId;
    private final String name;
    private final String category; // ELECTRONICS, FASHION, GROCERY
    private final double originalPrice;
    private final String membership; // REGULAR, SILVER, GOLD, PLATINUM

    public Product(String productId, String name, String category, double originalPrice, String membership) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.originalPrice = originalPrice;
        this.membership = membership;
    }

    public String getProductId() { return productId; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getOriginalPrice() { return originalPrice; }
    public String getMembership() { return membership; }
}

// Custom functional interface: accepts a product and returns its discount percentage
@FunctionalInterface
interface DiscountPolicy {
    double getDiscountPercentage(Product product);
}

public class ProductDiscountEngine {

    // Membership discounts: REGULAR 0%; SILVER 5%; GOLD 10%; PLATINUM 15%
    public static final DiscountPolicy MEMBERSHIP_DISCOUNT = product -> {
        switch (product.getMembership().toUpperCase()) {
            case "SILVER": return 5.0;
            case "GOLD": return 10.0;
            case "PLATINUM": return 15.0;
            default: return 0.0;
        }
    };

    // Category discount: ELECTRONICS 5%; FASHION 10%; GROCERY 2%
    public static final DiscountPolicy CATEGORY_DISCOUNT = product -> {
        switch (product.getCategory().toUpperCase()) {
            case "ELECTRONICS": return 5.0;
            case "FASHION": return 10.0;
            case "GROCERY": return 2.0;
            default: return 0.0;
        }
    };

    // BiFunction: Calculate final discounted price from original price and total discount percentage
    public static final BiFunction<Double, Double, Double> PRICE_CALCULATOR =
        (originalPrice, totalDiscountPercent) -> originalPrice * (1 - totalDiscountPercent / 100.0);

    // UnaryOperator: Apply additional 100 discount if final price exceeds 5,000 (applied only once)
    public static final UnaryOperator<Double> EXTRA_DISCOUNT = price ->
        price > 5000 ? price - 100 : price;

    // Validates product constraints
    public static boolean isValid(Product product) {
        if (product.getProductId() == null || product.getProductId().trim().isEmpty()) {
            System.out.println("Error: Product ID cannot be empty.");
            return false;
        }
        if (product.getOriginalPrice() <= 0) {
            System.out.println("Error: Product price must be positive.");
            return false;
        }
        if (!"REGULAR".equalsIgnoreCase(product.getMembership()) &&
            !"SILVER".equalsIgnoreCase(product.getMembership()) &&
            !"GOLD".equalsIgnoreCase(product.getMembership()) &&
            !"PLATINUM".equalsIgnoreCase(product.getMembership())) {
            System.out.println("Error: Invalid membership. Must be REGULAR, SILVER, GOLD, or PLATINUM.");
            return false;
        }
        if (!"ELECTRONICS".equalsIgnoreCase(product.getCategory()) &&
            !"FASHION".equalsIgnoreCase(product.getCategory()) &&
            !"GROCERY".equalsIgnoreCase(product.getCategory())) {
            System.out.println("Error: Invalid category. Must be ELECTRONICS, FASHION, or GROCERY.");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Product> products = new ArrayList<>();

        System.out.print("Enter number of products: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nProduct " + (i + 1) + ":");
            System.out.print("Enter Product ID: ");
            String productId = scanner.nextLine();
            System.out.print("Enter Product Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Category (ELECTRONICS/FASHION/GROCERY): ");
            String category = scanner.nextLine();
            System.out.print("Enter Original Price: ");
            double originalPrice = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Enter Membership (REGULAR/SILVER/GOLD/PLATINUM): ");
            String membership = scanner.nextLine();

            products.add(new Product(productId, name, category, originalPrice, membership));
        }

        System.out.println("\n========== DYNAMIC PRODUCT DISCOUNT ENGINE ==========");
        System.out.println();

        for (Product product : products) {
            if (!isValid(product)) {
                continue;
            }

            double membershipDisc = MEMBERSHIP_DISCOUNT.getDiscountPercentage(product);
            double categoryDisc = CATEGORY_DISCOUNT.getDiscountPercentage(product);

            // Total discount cannot exceed 25%
            double totalDiscount = Math.min(membershipDisc + categoryDisc, 25.0);

            // BiFunction: Calculate final discounted price
            double discountedPrice = PRICE_CALCULATOR.apply(product.getOriginalPrice(), totalDiscount);

            // UnaryOperator: Apply extra 100 discount if price exceeds 5000 (only once)
            double finalPrice = EXTRA_DISCOUNT.apply(discountedPrice);

            // Final price cannot be negative
            if (finalPrice < 0) {
                finalPrice = 0;
            }

            System.out.println("Product: " + product.getName());
            System.out.println("Original Price: " + product.getOriginalPrice());
            System.out.println("Membership Discount: " + (int) membershipDisc + "%");
            System.out.println("Category Discount: " + (int) categoryDisc + "%");
            System.out.println("Final Price: " + (int) finalPrice);
            System.out.println();
        }

        System.out.println("=====================================================");
        scanner.close();
    }
}
