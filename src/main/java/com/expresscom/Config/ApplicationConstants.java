package com.expresscom.Config;

/**
 * Central repository for application-wide constants.
 *
 * <p>This class contains all magic numbers, configuration values, and constant strings
 * used throughout the application. Centralizing constants improves maintainability
 * and reduces the risk of errors from scattered literal values.
 *
 * <p>This class cannot be instantiated and all members are static.
 *
 * @author debabrata
 * @version 1.0
 * @since 1.0
 */
public final class ApplicationConstants {

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private ApplicationConstants() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /**
     * Default configuration values for the application.
     */
    public static final class Defaults {
        /** Default product quantity for cart */
        public static final int DEFAULT_CART_QUANTITY = 2;

        /** Default adult age threshold */
        public static final int ADULT_AGE_THRESHOLD = 18;

        private Defaults() {
            throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
        }
    }

    /**
     * Sample data constants for demo/testing purposes.
     */
    public static final class SampleData {
        /** Sample user name */
        public static final String SAMPLE_USER_NAME = "John";

        /** Sample user email */
        public static final String SAMPLE_USER_EMAIL = "john@example.com";

        /** Sample user age */
        public static final int SAMPLE_USER_AGE = 30;

        /** Sample product name */
        public static final String SAMPLE_PRODUCT_NAME = "Laptop";

        /** Sample product price */
        public static final double SAMPLE_PRODUCT_PRICE = 999.99;

        /** Sample coupon code */
        public static final String SAMPLE_COUPON_CODE = "SAVE10";

        /** Sample coupon name */
        public static final String SAMPLE_COUPON_NAME = "Large purchase discount coupon.";

        /** Sample coupon description */
        public static final String SAMPLE_COUPON_DESCRIPTION = "Get 10% off on your total purchase.";

        /** Sample coupon minimum cart value */
        public static final double SAMPLE_COUPON_MIN_CART_VALUE = 1000.0;

        /** Sample coupon discount percentage */
        public static final double SAMPLE_COUPON_DISCOUNT_PERCENTAGE = 10.0;

        private SampleData() {
            throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
        }
    }

    /**
     * Display and formatting constants.
     */
    public static final class Display {
        /** Currency symbol */
        public static final String CURRENCY_SYMBOL = "$";

        /** Decimal format pattern for currency */
        public static final String CURRENCY_FORMAT = "%.2f";

        /** Section separator */
        public static final String SECTION_SEPARATOR = "\n";

        /** Header prefix */
        public static final String HEADER_PREFIX = "===";

        private Display() {
            throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
        }
    }

    /**
     * Business rule constants.
     */
    public static final class BusinessRules {
        /** Minimum discount percentage allowed */
        public static final double MIN_DISCOUNT_PERCENTAGE = 0.0;

        /** Maximum discount percentage allowed */
        public static final double MAX_DISCOUNT_PERCENTAGE = 100.0;

        /** Minimum cart value for orders */
        public static final double MIN_CART_VALUE = 0.0;

        private BusinessRules() {
            throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
        }
    }
}
