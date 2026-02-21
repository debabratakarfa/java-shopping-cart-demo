package com.expresscom;

import static com.expresscom.Config.ApplicationConstants.Defaults.DEFAULT_CART_QUANTITY;
import static com.expresscom.Config.ApplicationConstants.SampleData.SAMPLE_COUPON_CODE;
import static com.expresscom.Config.ApplicationConstants.SampleData.SAMPLE_COUPON_DESCRIPTION;
import static com.expresscom.Config.ApplicationConstants.SampleData.SAMPLE_COUPON_DISCOUNT_PERCENTAGE;
import static com.expresscom.Config.ApplicationConstants.SampleData.SAMPLE_COUPON_MIN_CART_VALUE;
import static com.expresscom.Config.ApplicationConstants.SampleData.SAMPLE_COUPON_NAME;
import static com.expresscom.Config.ApplicationConstants.SampleData.SAMPLE_PRODUCT_NAME;
import static com.expresscom.Config.ApplicationConstants.SampleData.SAMPLE_PRODUCT_PRICE;
import static com.expresscom.Config.ApplicationConstants.SampleData.SAMPLE_USER_AGE;
import static com.expresscom.Config.ApplicationConstants.SampleData.SAMPLE_USER_EMAIL;
import static com.expresscom.Config.ApplicationConstants.SampleData.SAMPLE_USER_NAME;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.expresscom.Cart.Cart;
import com.expresscom.Coupons.Coupon;
import com.expresscom.Products.Product;
import com.expresscom.Services.CouponService;
import com.expresscom.Services.OrderService;
import com.expresscom.UI.OutputFormatter;
import com.expresscom.Users.User;

/**
 * Main application entry point demonstrating e-commerce functionality.
 *
 * <p>This class demonstrates the usage of domain models (User, Product, Cart, Coupon)
 * along with service layer classes (OrderService, CouponService) following enterprise
 * architecture patterns including:
 * <ul>
 *   <li>Separation of Concerns - Business logic in services, presentation in OutputFormatter</li>
 *   <li>Single Responsibility Principle - Each class has one clear purpose</li>
 *   <li>Dependency Injection - Services are injected rather than hardcoded</li>
 *   <li>Proper logging using SLF4J</li>
 *   <li>Centralized constants management</li>
 *   <li>Clean code practices with meaningful names and documentation</li>
 * </ul>
 *
 * @author debabrata
 * @version 2.0
 * @since 1.0
 */
public class Main {

    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    private final OrderService orderService;
    private final CouponService couponService;

    /**
     * Constructs Main with required service dependencies.
     *
     * @param orderService Service for order-related operations
     * @param couponService Service for coupon-related operations
     */
    public Main(OrderService orderService, CouponService couponService) {
        this.orderService = orderService;
        this.couponService = couponService;
        logger.info("Main application initialized with services");
    }

    /**
     * Application entry point.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        logger.info("Application started");

        try {
            // Initialize services (in a real enterprise app, use dependency injection framework)
            OrderService orderService = new OrderService();
            CouponService couponService = new CouponService();

            // Create and run the application
            Main application = new Main(orderService, couponService);
            application.run();

            logger.info("Application completed successfully");
        } catch (Exception e) {
            logger.error("Application failed with error", e);
            OutputFormatter.displayError("An unexpected error occurred: " + e.getMessage());
            System.exit(1);
        }
    }

    /**
     * Main application workflow demonstrating the e-commerce functionality.
     */
    public void run() {
        // Step 1: Create user and display welcome
        User user = createAndWelcomeUser();

        // Step 2: Create product
        Product product = createProduct();

        // Step 3: Create shopping cart
        Cart cart = createShoppingCart(user, product);

        // Step 4: Display cart information
        displayCartDetails(user, product, cart);

        // Step 5: Create and apply coupon
        Coupon coupon = createCoupon();
        applyCouponToCart(coupon, cart);
    }

    /**
     * Creates a user and displays welcome message.
     *
     * @return The created user
     */
    private User createAndWelcomeUser() {
        logger.debug("Creating user with sample data");
        User user = orderService.createUser(SAMPLE_USER_NAME, SAMPLE_USER_EMAIL, SAMPLE_USER_AGE);

        // Display welcome message
        OutputFormatter.displayWelcomeMessage(user);

        // Update age to demonstrate setter usage
        user.setAge(SAMPLE_USER_AGE + 1);

        // Check and display user qualification
        OutputFormatter.displayUserQualification(user);

        return user;
    }

    /**
     * Creates a product for the demonstration.
     *
     * @return The created product
     */
    private Product createProduct() {
        logger.debug("Creating product with sample data");
        return orderService.createProduct(SAMPLE_PRODUCT_NAME, SAMPLE_PRODUCT_PRICE);
    }

    /**
     * Creates a shopping cart for the user with the specified product.
     *
     * @param user The user creating the cart
     * @param product The product to add to the cart
     * @return The created cart
     */
    private Cart createShoppingCart(User user, Product product) {
        logger.debug("Creating shopping cart");
        return orderService.createCart(user, product, DEFAULT_CART_QUANTITY);
    }

    /**
     * Displays comprehensive cart details.
     *
     * @param user The user who owns the cart
     * @param product The product in the cart
     * @param cart The cart to display
     */
    private void displayCartDetails(User user, Product product, Cart cart) {
        logger.debug("Displaying cart details");
        OutputFormatter.displayCartInformation(user, product, cart);
    }

    /**
     * Creates a coupon for the demonstration.
     *
     * @return The created coupon
     */
    private Coupon createCoupon() {
        logger.debug("Creating coupon with sample data");
        Coupon coupon = new Coupon(
                SAMPLE_COUPON_CODE,
                SAMPLE_COUPON_NAME,
                SAMPLE_COUPON_DESCRIPTION,
                SAMPLE_COUPON_MIN_CART_VALUE,
                SAMPLE_COUPON_DISCOUNT_PERCENTAGE
        );

        OutputFormatter.displayCouponDetails(coupon);
        return coupon;
    }

    /**
     * Applies a coupon to the cart and displays the result.
     *
     * @param coupon The coupon to apply
     * @param cart The cart to apply the coupon to
     */
    private void applyCouponToCart(Coupon coupon, Cart cart) {
        logger.debug("Applying coupon to cart");
        double cartTotal = orderService.calculateCartTotal(cart);

        CouponService.CouponApplicationResult result = couponService.applyCoupon(coupon, cartTotal);
        OutputFormatter.displayCouponApplicationResult(result);
    }
}
