
/*
 * Problem 3: Product Recommendation and Fallback Pricing
 * Industry: E-Commerce
 * Difficulty: Easy
 * Functional concepts: Optional, map(), flatMap(), orElseGet(), filter()
 * Scenario: An e-commerce platform searches products by ID. Some products may be unavailable,
 * and some may not have an active promotional price. Retrieve product details and calculate
 * a final selling price safely.
 *
 * All inputs are taken from the user via Scanner.
 */

package main.java.java_optional_interface;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

// Product class with optional promotional price
class Product {
    private final String productId;
    private final String productName;
    private final double originalPrice;
    private final Optional<Double> promotionalPrice; // Optional - may not exist
    private final String availability; // AVAILABLE or OUT_OF_STOCK
    private final String category;

    public Product(String productId, String productName, double originalPrice,
                   Optional<Double> promotionalPrice, String availability, String category) {
        this.productId = productId;
        this.productName = productName;
        this.originalPrice = originalPrice;
        this.promotionalPrice = promotionalPrice;
        this.availability = availability;
        this.category = category;
    }

    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public double getOriginalPrice() { return originalPrice; }
    public Optional<Double> getPromotionalPrice() { return promotionalPrice; }
    public String getAvailability() { return availability; }
    public String getCategory() { return category; }
}

// Repository to find product by ID using Optional
class ProductRepository {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    public Optional<Product> findById(String productId) {
        return products.stream()
                .filter(p -> p.getProductId().equals(productId))
                .findFirst();
    }
}

public class ProductRecommendationAndFallbackPricing {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductRepository repo = new ProductRepository();

        // Pre-populate sample products
        repo.addProduct(new Product("PR101", "Laptop", 80000,
                Optional.of(70000.0), "AVAILABLE", "ELECTRONICS"));
        repo.addProduct(new Product("PR102", "Mobile", 30000,
                Optional.empty(), "AVAILABLE", "ELECTRONICS")); // No promotional price
        repo.addProduct(new Product("PR103", "Headphones", 5000,
                Optional.of(6000.0), "AVAILABLE", "ACCESSORIES")); // Promo price > original (invalid)
        repo.addProduct(new Product("PR104", "Monitor", 15000,
                Optional.of(12000.0), "OUT_OF_STOCK", "ELECTRONICS"));

        System.out.println("========== PRODUCT SEARCH ==========\n");

        System.out.print("Enter number of searches: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter product ID to search: ");
            String productId = scanner.nextLine();

            // Use Optional<Product> from repository
            Optional<Product> optionalProduct = repo.findById(productId);

            if (optionalProduct.isEmpty()) {
                // Product not found - use orElseGet() for lazy fallback
                System.out.println("\nProduct: " + productId);
                System.out.println("Status: PRODUCT NOT FOUND");
                String fallback = optionalProduct.orElseGet(() -> {
                    System.out.println("Generating fallback response...");
                    return new Product("UNKNOWN", "Unknown Product", 0,
                            Optional.empty(), "UNAVAILABLE", "UNKNOWN");
                }).getProductName();
                System.out.println("Fallback: No product information available for " + fallback);
                System.out.println();
                continue;
            }

            Product product = optionalProduct.get();

            // Check if product is available
            if (!product.getAvailability().equalsIgnoreCase("AVAILABLE")) {
                System.out.println("\nProduct: " + product.getProductName());
                System.out.println("Status: NOT AVAILABLE");
                System.out.println("Reason: Product is out of stock.");
                System.out.println();
                continue;
            }

            System.out.println("\nProduct: " + product.getProductName());
            System.out.println("Original Price: " + product.getOriginalPrice());

            // Use flatMap() to retrieve promotional price from Optional<Double> inside product
            // flatMap() navigates nested Optional without creating Optional<Optional<Double>>
            Optional<Double> promoPrice = optionalProduct
                    .map(Product::getPromotionalPrice)        // Optional<Optional<Double>>
                    .flatMap(optionalPrice -> optionalPrice); // Optional<Double>

            // Use filter() to ensure promotional price is valid:
            // - Must be positive
            // - Must be lower than original price
            Optional<Double> validPromoPrice = promoPrice
                    .filter(p -> p > 0 && p < product.getOriginalPrice());

            // Calculate final price
            double finalPrice;
            if (validPromoPrice.isPresent()) {
                System.out.println("Promotional Price: " + validPromoPrice.get());
                finalPrice = validPromoPrice.get();
            } else {
                // Promotional price is missing, negative, or higher than original
                if (promoPrice.isEmpty()) {
                    System.out.println("Promotional Price: Not Available");
                } else {
                    System.out.println("Promotional Price: Invalid Offer");
                }
                finalPrice = product.getOriginalPrice(); // Fall back to original price
            }

            System.out.println("Final Price: " + finalPrice);
            System.out.println();
        }

        System.out.println("====================================");
        scanner.close();
    }
}
