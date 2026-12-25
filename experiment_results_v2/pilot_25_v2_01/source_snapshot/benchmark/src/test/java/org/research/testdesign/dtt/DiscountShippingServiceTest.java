package org.research.testdesign.dtt;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DiscountShippingServiceTest {
    private final DiscountShippingService service = new DiscountShippingService();

    @Test
    void testGoldTier() {
        var high = service.calculatePricing(DiscountShippingService.Tier.GOLD, 60.0, null);
        assertEquals(20.0, high.discountPercentage());
        assertEquals(DiscountShippingService.ShippingType.FREE, high.shippingType());

        var low = service.calculatePricing(DiscountShippingService.Tier.GOLD, 40.0, null);
        assertEquals(15.0, low.discountPercentage());
        assertEquals(DiscountShippingService.ShippingType.STANDARD, low.shippingType());
    }

    @Test
    void testSilverTier() {
        var high = service.calculatePricing(DiscountShippingService.Tier.SILVER, 80.0, null);
        assertEquals(10.0, high.discountPercentage());
        assertEquals(DiscountShippingService.ShippingType.FREE, high.shippingType());

        var coupon = service.calculatePricing(DiscountShippingService.Tier.SILVER, 50.0, "SAVE5");
        assertEquals(5.0, coupon.discountPercentage());

        var standard = service.calculatePricing(DiscountShippingService.Tier.SILVER, 50.0, "NONE");
        assertEquals(0.0, standard.discountPercentage());
    }

    @Test
    void testBronzeTier() {
        var free = service.calculatePricing(DiscountShippingService.Tier.BRONZE, 120.0, null);
        assertEquals(DiscountShippingService.ShippingType.FREE, free.shippingType());

        var standard = service.calculatePricing(DiscountShippingService.Tier.BRONZE, 80.0, null);
        assertEquals(DiscountShippingService.ShippingType.STANDARD, standard.shippingType());
    }

    @Test
    void testInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> service.calculatePricing(null, 50.0, null));
        assertThrows(IllegalArgumentException.class, () -> service.calculatePricing(DiscountShippingService.Tier.GOLD, -10.0, null));
    }
}
