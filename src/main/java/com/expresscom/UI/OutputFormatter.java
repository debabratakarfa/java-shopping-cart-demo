package com.expresscom.UI;

import static com.expresscom.Config.ApplicationConstants.Display.CURRENCY_FORMAT;
import static com.expresscom.Config.ApplicationConstants.Display.CURRENCY_SYMBOL;
import static com.expresscom.Config.ApplicationConstants.Display.HEADER_PREFIX;
import static com.expresscom.Config.ApplicationConstants.Display.SECTION_SEPARATOR;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.expresscom.Cart.Cart;
import com.expresscom.Coupons.Coupon;
import com.expresscom.Products.Product;
import com.expresscom.Services.CouponService;
import com.expresscom.Users.User;

/**
 * Utility class for formatting and displaying application output.
 *
 * <p>This class separates presentation logic from business logic,
 * following the Single Responsibility Principle. All console output
 * formatting is centralized here for consistency and maintainability.
 *
 * <p>This class cannot be instantiated and all methods are static.
 *
 * @author debabrata
 * @version 1.0
 * @since 1.0
 */
public final class OutputFormatter {

    private static final Logger logger = LoggerFactory.getLogger(OutputFormatter.class);

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private OutputFormatter() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /**
     * Displays a welcome message for the user.
     *
     * @param user The user to welcome
     */
    public static void displayWelcomeMessage(User user) {
        if (user == null) {
            logger.warn("Cannot display welcome message: user is null");
            return;
        }
        System.out.println(SECTION_SEPARATOR + "Hi " + user.getName() + SECTION_SEPARATOR);
        logger.debug("Welcome message displayed for user: {}", user.getName());
    }

    /**
     * Displays user qualification status for purchase.
     *
     * @param user The user to check
     */
    public static void displayUserQualification(User user) {
        if (user == null) {
            logger.warn("Cannot display user qualification: user is null");
            return;
        }
        if (user.isAdult()) {
            System.out.println(user.getName() + " qualifies for the purchase." + SECTION_SEPARATOR);
            logger.debug("User {} qualifies for purchase", user.getName());
        }
    }

    /**
     * Displays comprehensive cart information.
     *
     * @param user The user who owns the cart
     * @param product The product in the cart
     * @param cart The cart containing the order details
     */
    public static void displayCartInformation(User user, Product product, Cart cart) {
        if (user == null || product == null || cart == null) {
            logger.warn("Cannot display cart information: one or more parameters are null");
            return;
        }

        System.out.println("Customer Name: " + user.getName() + " (" + user.getId() + ")" + ", your Cart details here.");
        System.out.println("Product Name: " + product.getProductName() + " (" + product.getId() + ")");
        System.out.println("Product Price: " + CURRENCY_SYMBOL + formatCurrency(product.getPrice()) + " per unit");
        System.out.println("Product Quantity: " + cart.getQuantity());
        System.out.println("Cart total value: " + CURRENCY_SYMBOL + formatCurrency(cart.calculateCartTotalValue()));

        logger.debug("Cart information displayed for user {} with product {}", user.getName(), product.getProductName());
    }

    /**
     * Displays detailed coupon information.
     *
     * @param coupon The coupon to display
     */
    public static void displayCouponDetails(Coupon coupon) {
        if (coupon == null) {
            logger.warn("Cannot display coupon details: coupon is null");
            return;
        }

        System.out.println(SECTION_SEPARATOR + "Coupon Details:");
        System.out.println("Coupon ID: " + coupon.getCouponId());
        System.out.println("Coupon Name: " + coupon.getName());
        System.out.println("Coupon Description: " + coupon.getDescription());
        System.out.println("Coupon Condition: " + coupon.getCondition());
        System.out.println("Minimum Cart Value: " + CURRENCY_SYMBOL + formatCurrency(coupon.getMinimumCartValue()));
        System.out.println("Discount Percentage: " + coupon.getDiscountPercentage() + "%");

        logger.debug("Coupon details displayed: {}", coupon.getName());
    }

    /**
     * Displays the result of coupon application.
     *
     * @param result The result of the coupon application
     */
    public static void displayCouponApplicationResult(CouponService.CouponApplicationResult result) {
        if (result == null) {
            logger.warn("Cannot display coupon application result: result is null");
            return;
        }

        System.out.println(SECTION_SEPARATOR);
        if (result.isApplied()) {
            System.out.println("Coupon Applied Successfully!");
            System.out.println("Original Cart Total: " + CURRENCY_SYMBOL + formatCurrency(result.getOriginalTotal()));
            System.out.println("Discount Amount: -" + CURRENCY_SYMBOL + formatCurrency(result.getDiscountAmount()));
            System.out.println("Final Cart Total: " + CURRENCY_SYMBOL + formatCurrency(result.getFinalTotal()));
            logger.info("Coupon application success displayed: discount=${}, final=${}",
                    result.getDiscountAmount(), result.getFinalTotal());
        } else {
            System.out.println("Coupon Cannot Be Applied!");
            System.out.println("Cart Total: " + CURRENCY_SYMBOL + formatCurrency(result.getOriginalTotal()));
            System.out.println(result.getMessage());
            logger.info("Coupon application failure displayed: {}", result.getMessage());
        }
    }

    /**
     * Displays a section header.
     *
     * @param title The title of the section
     */
    public static void displaySectionHeader(String title) {
        if (title == null || title.trim().isEmpty()) {
            logger.warn("Cannot display section header: title is null or empty");
            return;
        }
        System.out.println(SECTION_SEPARATOR + HEADER_PREFIX + " " + title + " " + HEADER_PREFIX);
        logger.debug("Section header displayed: {}", title);
    }

    /**
     * Formats a currency value with two decimal places.
     *
     * @param value The value to format
     * @return Formatted string representation of the currency value
     */
    public static String formatCurrency(double value) {
        return String.format(CURRENCY_FORMAT, value);
    }

    /**
     * Displays an error message.
     *
     * @param message The error message to display
     */
    public static void displayError(String message) {
        if (message == null || message.trim().isEmpty()) {
            logger.warn("Cannot display error: message is null or empty");
            return;
        }
        System.err.println("ERROR: " + message);
        logger.error("Error displayed: {}", message);
    }

    /**
     * Displays an informational message.
     *
     * @param message The informational message to display
     */
    public static void displayInfo(String message) {
        if (message == null || message.trim().isEmpty()) {
            logger.warn("Cannot display info: message is null or empty");
            return;
        }
        System.out.println(message);
        logger.debug("Info displayed: {}", message);
    }
}
