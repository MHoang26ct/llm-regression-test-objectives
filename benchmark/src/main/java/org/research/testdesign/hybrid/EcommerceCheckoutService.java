package org.research.testdesign.hybrid;

public class EcommerceCheckoutService {
    public enum SessionState { CART, AWAITING_PAYMENT, COMPLETED, ABANDONED }
    public enum CheckoutStatus { SUCCESS, OUT_OF_STOCK, INVALID_QUANTITY, INVALID_STATE, PAYMENT_REJECTED }

    public record CheckoutResult(CheckoutStatus status, double finalPrice, SessionState state) {}

    public static final int MIN_QUANTITY = 1;
    public static final int MAX_QUANTITY = 50;

    private SessionState state = SessionState.CART;
    private int stock;

    public EcommerceCheckoutService(int initialStock) {
        this.stock = initialStock;
    }

    public CheckoutResult preparePayment(int quantity, double unitPrice, boolean isVipMember, String couponCode) {
        if (state != SessionState.CART) {
            return new CheckoutResult(CheckoutStatus.INVALID_STATE, 0.0, state);
        }
        if (quantity < MIN_QUANTITY || quantity > MAX_QUANTITY) {
            return new CheckoutResult(CheckoutStatus.INVALID_QUANTITY, 0.0, state);
        }
        if (quantity > stock) {
            return new CheckoutResult(CheckoutStatus.OUT_OF_STOCK, 0.0, state);
        }

        double subtotal = quantity * unitPrice;
        double discountRate = 0.0;
        if (isVipMember) {
            discountRate += 0.15;
        }
        if ("DISCOUNT10".equalsIgnoreCase(couponCode)) {
            discountRate += 0.10;
        }
        if (subtotal >= 100.0) {
            discountRate += 0.05;
        }

        double finalPrice = Math.max(0.0, subtotal * (1.0 - discountRate));
        state = SessionState.AWAITING_PAYMENT;
        return new CheckoutResult(CheckoutStatus.SUCCESS, finalPrice, state);
    }

    public CheckoutResult confirmPayment(boolean paymentSuccess, int quantity) {
        if (state != SessionState.AWAITING_PAYMENT) {
            return new CheckoutResult(CheckoutStatus.INVALID_STATE, 0.0, state);
        }
        if (paymentSuccess) {
            stock -= quantity;
            state = SessionState.COMPLETED;
            return new CheckoutResult(CheckoutStatus.SUCCESS, 0.0, state);
        } else {
            state = SessionState.ABANDONED;
            return new CheckoutResult(CheckoutStatus.PAYMENT_REJECTED, 0.0, state);
        }
    }

    public SessionState getState() { return state; }
    public int getStock() { return stock; }
}
