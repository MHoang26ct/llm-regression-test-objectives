package org.research.testdesign.dtt;

public class DiscountShippingService {
    public enum Tier { GOLD, SILVER, BRONZE }
    public enum ShippingType { FREE, STANDARD }

    public record PricingResult(double discountPercentage, ShippingType shippingType, String ruleApplied) {}

    public PricingResult calculatePricing(Tier tier, double orderAmount, String couponCode) {
        if (tier == null) {
            throw new IllegalArgumentException("Customer tier must not be null");
        }
        if (orderAmount < 0.0) {
            throw new IllegalArgumentException("Order amount cannot be negative");
        }
        boolean hasSave5Coupon = "SAVE5".equalsIgnoreCase(couponCode);

        if (tier == Tier.GOLD) {
            if (orderAmount >= 50.0) {
                return new PricingResult(20.0, ShippingType.FREE, "Gold tier order >= $50: 20% discount and free shipping");
            } else {
                return new PricingResult(15.0, ShippingType.STANDARD, "Gold tier order < $50: 15% discount and standard shipping");
            }
        } else if (tier == Tier.SILVER) {
            if (orderAmount >= 75.0) {
                return new PricingResult(10.0, ShippingType.FREE, "Silver tier order >= $75: 10% discount and free shipping");
            } else if (hasSave5Coupon) {
                return new PricingResult(5.0, ShippingType.STANDARD, "Silver tier with SAVE5 coupon: 5% discount and standard shipping");
            } else {
                return new PricingResult(0.0, ShippingType.STANDARD, "Silver tier below threshold: standard pricing");
            }
        } else { // BRONZE
            if (orderAmount >= 100.0) {
                return new PricingResult(0.0, ShippingType.FREE, "Bronze tier order >= $100: free shipping");
            } else {
                return new PricingResult(0.0, ShippingType.STANDARD, "Bronze tier standard order");
            }
        }
    }
}
