package com.expresscom.Coupons;

import java.util.UUID;

/**
 * Coupon class representing a discount coupon with identifier, name, description, condition, and minimum cart value.
 *
 * This class contains: Coupon ID (the unique identifier of the coupon),
 * Name (the display name of the coupon), Description (detailed description of the coupon),
 * Condition (the conditions that must be met to use the coupon), and
 * Minimum Cart Value (the minimum cart total required to use the coupon).
 *
 * The class provides methods to manage coupon information and validate coupon conditions.
 *
 * @author debabrata
 * @version 1.0
 * @since 1.0
 */
public class Coupon {

    /** Unique identifier for the coupon (immutable once set) */
    private UUID couponId;

    /** Display name of the coupon */
    private String name;

    /** Detailed description of the coupon */
    private String description;

    /** Conditions that must be met to use the coupon */
    private String condition;

    /** Minimum cart value required to use the coupon (must be non-negative) */
    private double minimumCartValue;

    /** Discount percentage (0-100) to be applied when coupon is used */
    private double discountPercentage;

    /**
     * Default constructor that initializes all fields with default values.
     */
    public Coupon() {
        this.couponId = UUID.randomUUID();
        this.name = "";
        this.description = "";
        this.condition = "";
        this.minimumCartValue = 0.0;
        this.discountPercentage = 0.0;
    }

    /**
     * Constructor that initializes all fields with provided values.
     * A unique coupon ID is automatically generated.
     *
     * @param name The display name of the coupon
     * @param description The detailed description of the coupon
     * @param condition The conditions that must be met to use the coupon
     * @param minimumCartValue The minimum cart value required to use the coupon (must be non-negative)
     * @param discountPercentage The discount percentage (0-100) to apply
     * @throws IllegalArgumentException if any parameter is null or minimumCartValue is negative or discountPercentage is invalid
     */
    public Coupon(String name, String description, String condition, double minimumCartValue, double discountPercentage) {
        this.couponId = UUID.randomUUID();
        validateCouponParameters(name, description, condition, minimumCartValue, discountPercentage);
        this.name = name;
        this.description = description;
        this.condition = condition;
        this.minimumCartValue = minimumCartValue;
        this.discountPercentage = discountPercentage;
    }

    /**
     * Constructor that initializes all fields including a specific coupon ID.
     * This constructor is useful when you need to set a specific coupon ID (e.g., when
     * deserializing from a database or external source).
     *
     * @param couponId The unique identifier for the coupon (must not be null)
     * @param name The display name of the coupon
     * @param description The detailed description of the coupon
     * @param condition The conditions that must be met to use the coupon
     * @param minimumCartValue The minimum cart value required to use the coupon (must be non-negative)
     * @param discountPercentage The discount percentage (0-100) to apply
     * @throws IllegalArgumentException if couponId or any parameter is null, or minimumCartValue is negative or discountPercentage is invalid
     */
    public Coupon(UUID couponId, String name, String description, String condition, double minimumCartValue, double discountPercentage) {
        if (couponId == null) {
            throw new IllegalArgumentException("Coupon ID cannot be null");
        }
        this.couponId = couponId;
        validateCouponParameters(name, description, condition, minimumCartValue, discountPercentage);
        this.name = name;
        this.description = description;
        this.condition = condition;
        this.minimumCartValue = minimumCartValue;
        this.discountPercentage = discountPercentage;
    }

    /**
     * Validates that coupon parameters are not null and minimumCartValue is non-negative.
     *
     * @param name The name to validate
     * @param description The description to validate
     * @param condition The condition to validate
     * @param minimumCartValue The minimum cart value to validate
     * @param discountPercentage The discount percentage to validate (0-100)
     * @throws IllegalArgumentException if any parameter is null or minimumCartValue is negative or discountPercentage is invalid
     */
    private void validateCouponParameters(String name, String description, String condition, double minimumCartValue, double discountPercentage) {
        if (name == null) {
            throw new IllegalArgumentException("Coupon name cannot be null");
        }
        if (description == null) {
            throw new IllegalArgumentException("Coupon description cannot be null");
        }
        if (condition == null) {
            throw new IllegalArgumentException("Coupon condition cannot be null");
        }
        if (minimumCartValue < 0) {
            throw new IllegalArgumentException("Minimum cart value cannot be negative: " + minimumCartValue);
        }
        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Discount percentage must be between 0 and 100: " + discountPercentage);
        }
    }

    /**
     * Gets the unique identifier (UUID) of the coupon.
     *
     * @return The UUID of the coupon (never null)
     */
    public UUID getCouponId() {
        return couponId;
    }

    /**
     * Gets the name of the coupon.
     *
     * @return The name of the coupon
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the coupon.
     *
     * @param name The name to set (must not be null)
     * @throws IllegalArgumentException if name is null
     */
    public void setName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Coupon name cannot be null");
        }
        this.name = name;
    }

    /**
     * Gets the description of the coupon.
     *
     * @return The description of the coupon
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the coupon.
     *
     * @param description The description to set (must not be null)
     * @throws IllegalArgumentException if description is null
     */
    public void setDescription(String description) {
        if (description == null) {
            throw new IllegalArgumentException("Coupon description cannot be null");
        }
        this.description = description;
    }

    /**
     * Gets the condition of the coupon.
     *
     * @return The condition that must be met to use the coupon
     */
    public String getCondition() {
        return condition;
    }

    /**
     * Sets the condition of the coupon.
     *
     * @param condition The condition to set (must not be null)
     * @throws IllegalArgumentException if condition is null
     */
    public void setCondition(String condition) {
        if (condition == null) {
            throw new IllegalArgumentException("Coupon condition cannot be null");
        }
        this.condition = condition;
    }

    /**
     * Gets the minimum cart value required to use the coupon.
     *
     * @return The minimum cart value (always non-negative)
     */
    public double getMinimumCartValue() {
        return minimumCartValue;
    }

    /**
     * Sets the minimum cart value required to use the coupon.
     * This method validates that the minimum cart value is non-negative.
     *
     * @param minimumCartValue The minimum cart value to set (must be non-negative)
     * @throws IllegalArgumentException if minimumCartValue is negative
     */
    public void setMinimumCartValue(double minimumCartValue) {
        if (minimumCartValue < 0) {
            throw new IllegalArgumentException("Minimum cart value cannot be negative: " + minimumCartValue);
        }
        this.minimumCartValue = minimumCartValue;
    }

    /**
     * Gets the discount percentage for the coupon.
     *
     * @return The discount percentage (0-100)
     */
    public double getDiscountPercentage() {
        return discountPercentage;
    }

    /**
     * Sets the discount percentage for the coupon.
     * This method validates that the discount percentage is between 0 and 100.
     *
     * @param discountPercentage The discount percentage to set (must be between 0 and 100)
     * @throws IllegalArgumentException if discountPercentage is not between 0 and 100
     */
    public void setDiscountPercentage(double discountPercentage) {
        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Discount percentage must be between 0 and 100: " + discountPercentage);
        }
        this.discountPercentage = discountPercentage;
    }

    /**
     * Returns a string representation of the Coupon object.
     * <p>The format includes all fields: couponId, name, description, condition, minimumCartValue, and discountPercentage.
     *
     * @return A string representation of this Coupon in the format:
     *         "Coupon{couponId=<uuid>, name='...', description='...', condition='...', minimumCartValue=..., discountPercentage=...}"
     */
    @Override
    public String toString() {
        return "Coupon{couponId=" + couponId + ", name='" + name + "', description='" + description +
               "', condition='" + condition + "', minimumCartValue=" + minimumCartValue +
               ", discountPercentage=" + discountPercentage + "}";
    }
}
