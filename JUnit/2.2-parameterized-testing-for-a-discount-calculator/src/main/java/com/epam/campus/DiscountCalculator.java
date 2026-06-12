package com.epam.campus;

public class DiscountCalculator {
    // Constants for customer types
    public static final String REGULAR = "REGULAR";
    public static final String PREMIUM = "PREMIUM";
    public static final String VIP = "VIP";

    // Constants for discount thresholds and rates
    private static final double REGULAR_DISCOUNT_RATE = 0.05;  // 5%
    private static final double PREMIUM_DISCOUNT_RATE = 0.10;  // 10%
    private static final double VIP_DISCOUNT_RATE = 0.15;      // 15%

    private static final double MINIMUM_PURCHASE_FOR_DISCOUNT = 1000.0;
    private static final double BULK_PURCHASE_THRESHOLD = 5000.0;
    private static final double BULK_DISCOUNT_EXTRA = 0.05;    // Additional 5%

    /**
     * Calculates the final price after applying appropriate discounts
     * @param customerType type of customer (REGULAR, PREMIUM, or VIP)
     * @param purchaseAmount original purchase amount
     * @return final price after discount
     */
    public double calculateDiscount(String customerType, double purchaseAmount) {
        if (purchaseAmount < 0) {
            throw new IllegalArgumentException("Purchase amount cannot be negative");
        }

        double discount = 0.0;

        // Apply base discount based on customer type
        switch (customerType.toUpperCase()) {
            case REGULAR:
                if (purchaseAmount >= MINIMUM_PURCHASE_FOR_DISCOUNT) {
                    discount = REGULAR_DISCOUNT_RATE;
                }
                break;

            case PREMIUM:
                discount = PREMIUM_DISCOUNT_RATE;
                break;

            case VIP:
                discount = VIP_DISCOUNT_RATE;
                break;

            default:
                throw new IllegalArgumentException("Invalid customer type");
        }

        // Add extra discount for bulk purchases
        if (purchaseAmount >= BULK_PURCHASE_THRESHOLD) {
            discount += BULK_DISCOUNT_EXTRA;
        }

        // Calculate final price
        double discountAmount = purchaseAmount * discount;
        return purchaseAmount - discountAmount;
    }

    /**
     * Returns discount details as a formatted string
     */
    public String getDiscountDetails(String customerType, double purchaseAmount) {
        double finalPrice = calculateDiscount(customerType, purchaseAmount);
        double savedAmount = purchaseAmount - finalPrice;
        double discountPercentage = (savedAmount / purchaseAmount) * 100;

        return String.format(
                "Customer Type: %s%n" +
                        "Purchase Amount: $%.2f%n" +
                        "Final Price: $%.2f%n" +
                        "You Saved: $%.2f (%.1f%%)",
                customerType, purchaseAmount, finalPrice, savedAmount, discountPercentage);
    }
}
