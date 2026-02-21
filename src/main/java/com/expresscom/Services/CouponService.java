package com.expresscom.Services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.expresscom.Coupons.Coupon;

/**
 * Service class for handling coupon-related business logic.
 * Provides methods to validate and apply coupons to shopping carts.
 *
 * <p>This service encapsulates the business rules for coupon validation
 * and discount calculations, following the Single Responsibility Principle.
 *
 * @author debabrata
 * @version 1.0
 * @since 1.0
 */
public class CouponService {

    private static final Logger logger = LoggerFactory.getLogger(CouponService.class);

    /**
     * Result object for coupon application operations.
     * Contains the status of the operation and calculated values.
     */
    public static class CouponApplicationResult {
        private final boolean applied;
        private final double originalTotal;
        private final double discountAmount;
        private final double finalTotal;
        private final String message;

        public CouponApplicationResult(boolean applied, double originalTotal, double discountAmount,
                                       double finalTotal, String message) {
            this.applied = applied;
            this.originalTotal = originalTotal;
            this.discountAmount = discountAmount;
            this.finalTotal = finalTotal;
            this.message = message;
        }

        public boolean isApplied() {
            return applied;
        }

        public double getOriginalTotal() {
            return originalTotal;
        }

        public double getDiscountAmount() {
            return discountAmount;
        }

        public double getFinalTotal() {
            return finalTotal;
        }

        public String getMessage() {
            return message;
        }
    }

    /**
     * Validates if a coupon can be applied to the given cart total.
     *
     * @param coupon The coupon to validate
     * @param cartTotal The total value of the shopping cart
     * @return true if the coupon can be applied, false otherwise
     * @throws IllegalArgumentException if coupon is null or cartTotal is negative
     */
    public boolean canApplyCoupon(Coupon coupon, double cartTotal) {
        if (coupon == null) {
            logger.error("Coupon validation failed: coupon is null");
            throw new IllegalArgumentException("Coupon cannot be null");
        }
        if (cartTotal < 0) {
            logger.error("Coupon validation failed: cart total is negative: {}", cartTotal);
            throw new IllegalArgumentException("Cart total cannot be negative: " + cartTotal);
        }

        boolean canApply = cartTotal >= coupon.getMinimumCartValue();
        logger.debug("Coupon {} validation for cart total ${}: {}",
                coupon.getName(), cartTotal, canApply ? "PASSED" : "FAILED");

        return canApply;
    }

    /**
     * Applies a coupon to the cart total and calculates the discounted amount.
     *
     * @param coupon The coupon to apply
     * @param cartTotal The total value of the shopping cart
     * @return CouponApplicationResult containing the application status and calculated values
     * @throws IllegalArgumentException if coupon is null or cartTotal is negative
     */
    public CouponApplicationResult applyCoupon(Coupon coupon, double cartTotal) {
        if (coupon == null) {
            logger.error("Coupon application failed: coupon is null");
            throw new IllegalArgumentException("Coupon cannot be null");
        }
        if (cartTotal < 0) {
            logger.error("Coupon application failed: cart total is negative: {}", cartTotal);
            throw new IllegalArgumentException("Cart total cannot be negative: " + cartTotal);
        }

        if (!canApplyCoupon(coupon, cartTotal)) {
            double shortfall = coupon.getMinimumCartValue() - cartTotal;
            String message = String.format("Coupon cannot be applied. Cart total ($%.2f) is below minimum ($%.2f). Shortfall: $%.2f",
                    cartTotal, coupon.getMinimumCartValue(), shortfall);
            logger.info("Coupon {} application failed for cart total ${}: {}", coupon.getName(), cartTotal, message);
            return new CouponApplicationResult(false, cartTotal, 0.0, cartTotal, message);
        }

        double discountMultiplier = 1.0 - (coupon.getDiscountPercentage() / 100.0);
        double finalTotal = cartTotal * discountMultiplier;
        double discountAmount = cartTotal - finalTotal;

        String message = String.format("Coupon %s applied successfully! %.0f%% discount applied.",
                coupon.getName(), coupon.getDiscountPercentage());
        logger.info("Coupon {} applied to cart total ${}: discount amount=${}, final total=${}",
                coupon.getName(), cartTotal, discountAmount, finalTotal);

        return new CouponApplicationResult(true, cartTotal, discountAmount, finalTotal, message);
    }

    /**
     * Calculates the discount amount for a given cart total and coupon.
     *
     * @param coupon The coupon to use for calculation
     * @param cartTotal The total value of the shopping cart
     * @return The discount amount, or 0 if the coupon cannot be applied
     * @throws IllegalArgumentException if coupon is null or cartTotal is negative
     */
    public double calculateDiscount(Coupon coupon, double cartTotal) {
        if (coupon == null) {
            throw new IllegalArgumentException("Coupon cannot be null");
        }
        if (cartTotal < 0) {
            throw new IllegalArgumentException("Cart total cannot be negative: " + cartTotal);
        }

        if (!canApplyCoupon(coupon, cartTotal)) {
            return 0.0;
        }

        return cartTotal * (coupon.getDiscountPercentage() / 100.0);
    }
}
