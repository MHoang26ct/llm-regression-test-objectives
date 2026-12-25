package org.research.testdesign.hybrid;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EcommerceCheckoutServiceTest {
    @Test
    void testCheckoutSuccessWithVipAndCouponDiscount() {
        var service = new EcommerceCheckoutService(100);
        var prep = service.preparePayment(10, 20.0, true, "DISCOUNT10"); // subtotal 200, discount 15% + 10% + 5% = 30% -> $140
        assertEquals(EcommerceCheckoutService.CheckoutStatus.SUCCESS, prep.status());
        assertEquals(140.0, prep.finalPrice());
        assertEquals(EcommerceCheckoutService.SessionState.AWAITING_PAYMENT, prep.state());

        var confirm = service.confirmPayment(true, 10);
        assertEquals(EcommerceCheckoutService.CheckoutStatus.SUCCESS, confirm.status());
        assertEquals(EcommerceCheckoutService.SessionState.COMPLETED, confirm.state());
        assertEquals(90, service.getStock());
    }

    @Test
    void testBoundaryQuantitiesAndOutOfStock() {
        var service = new EcommerceCheckoutService(20);
        assertEquals(EcommerceCheckoutService.CheckoutStatus.INVALID_QUANTITY, service.preparePayment(0, 10.0, false, null).status());
        assertEquals(EcommerceCheckoutService.CheckoutStatus.INVALID_QUANTITY, service.preparePayment(51, 10.0, false, null).status());
        assertEquals(EcommerceCheckoutService.CheckoutStatus.OUT_OF_STOCK, service.preparePayment(25, 10.0, false, null).status());
    }

    @Test
    void testPaymentFailureAbandonsSession() {
        var service = new EcommerceCheckoutService(50);
        service.preparePayment(5, 10.0, false, null);
        var result = service.confirmPayment(false, 5);
        assertEquals(EcommerceCheckoutService.CheckoutStatus.PAYMENT_REJECTED, result.status());
        assertEquals(EcommerceCheckoutService.SessionState.ABANDONED, result.state());
        assertEquals(50, service.getStock());
    }
}
