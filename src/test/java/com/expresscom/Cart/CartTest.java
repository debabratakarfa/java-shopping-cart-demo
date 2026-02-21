package com.expresscom.Cart;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CartTest {

    private Cart cart;
    private String testUserId;
    private String testProductId;

    @BeforeEach
    void setUp() {
        testUserId = UUID.randomUUID().toString();
        testProductId = UUID.randomUUID().toString();
        cart = new Cart(testUserId, testProductId, 10.50, 3);
    }

    @Test
    void testDefaultConstructor() {
        Cart defaultCart = new Cart();
        assertNotNull(defaultCart.getCartId());
        assertEquals("", defaultCart.getUserId());
        assertEquals("", defaultCart.getProductId());
        assertEquals(0.0, defaultCart.getPrice(), 0.001);
        assertEquals(0, defaultCart.getQuantity());
        assertEquals(0.0, defaultCart.calculateCartTotalValue(), 0.001);
    }

    @Test
    void testConstructorWithFourParameters() {
        String userId = UUID.randomUUID().toString();
        String productId = UUID.randomUUID().toString();
        Cart newCart = new Cart(userId, productId, 25.99, 2);

        assertNotNull(newCart.getCartId());
        assertEquals(userId, newCart.getUserId());
        assertEquals(productId, newCart.getProductId());
        assertEquals(25.99, newCart.getPrice(), 0.001);
        assertEquals(2, newCart.getQuantity());
    }

    @Test
    void testConstructorWithFiveParameters() {
        UUID cartId = UUID.randomUUID();
        String userId = UUID.randomUUID().toString();
        String productId = UUID.randomUUID().toString();
        Cart newCart = new Cart(cartId, userId, productId, 15.75, 5);

        assertEquals(cartId, newCart.getCartId());
        assertEquals(userId, newCart.getUserId());
        assertEquals(productId, newCart.getProductId());
        assertEquals(15.75, newCart.getPrice(), 0.001);
        assertEquals(5, newCart.getQuantity());
    }

    @Test
    void testConstructorWithZeroPrice() {
        Cart freeCart = new Cart(testUserId, testProductId, 0.0, 1);
        assertEquals(0.0, freeCart.getPrice(), 0.001);
        assertEquals(0.0, freeCart.calculateCartTotalValue(), 0.001);
    }

    @Test
    void testConstructorWithZeroQuantity() {
        Cart emptyCart = new Cart(testUserId, testProductId, 10.0, 0);
        assertEquals(0, emptyCart.getQuantity());
        assertEquals(0.0, emptyCart.calculateCartTotalValue(), 0.001);
    }

    @Test
    void testConstructorWithNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Cart(testUserId, testProductId, -10.0, 1);
        }, "Constructor should throw IllegalArgumentException for negative price");
    }

    @Test
    void testConstructorWithNegativeQuantity() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Cart(testUserId, testProductId, 10.0, -1);
        }, "Constructor should throw IllegalArgumentException for negative quantity");
    }

    @Test
    void testConstructorWithNegativePriceAndQuantity() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Cart(testUserId, testProductId, -10.0, -1);
        }, "Constructor should throw IllegalArgumentException for negative price and quantity");
    }

    @Test
    void testGetCartId() {
        assertNotNull(cart.getCartId());
        assertTrue(cart.getCartId() instanceof UUID);
    }

    @Test
    void testUniqueCartIds() {
        Cart cart1 = new Cart(testUserId, testProductId, 10.0, 1);
        Cart cart2 = new Cart(testUserId, testProductId, 20.0, 2);
        assertNotEquals(cart1.getCartId(), cart2.getCartId(), "Each cart should have a unique UUID");
    }

    @Test
    void testGetUserId() {
        assertEquals(testUserId, cart.getUserId());
    }

    @Test
    void testGetProductId() {
        assertEquals(testProductId, cart.getProductId());
    }

    @Test
    void testGetPrice() {
        assertEquals(10.50, cart.getPrice(), 0.001);
    }

    @Test
    void testGetQuantity() {
        assertEquals(3, cart.getQuantity());
    }

    @Test
    void testSetUserId() {
        String newUserId = UUID.randomUUID().toString();
        cart.setUserId(newUserId);
        assertEquals(newUserId, cart.getUserId());
    }

    @Test
    void testSetUserIdToNull() {
        cart.setUserId(null);
        assertNull(cart.getUserId());
    }

    @Test
    void testSetUserIdToEmpty() {
        cart.setUserId("");
        assertEquals("", cart.getUserId());
    }

    @Test
    void testSetProductId() {
        String newProductId = UUID.randomUUID().toString();
        cart.setProductId(newProductId);
        assertEquals(newProductId, cart.getProductId());
    }

    @Test
    void testSetProductIdToNull() {
        cart.setProductId(null);
        assertNull(cart.getProductId());
    }

    @Test
    void testSetProductIdToEmpty() {
        cart.setProductId("");
        assertEquals("", cart.getProductId());
    }

    @Test
    void testSetPriceValid() {
        cart.setPrice(15.99);
        assertEquals(15.99, cart.getPrice(), 0.001);
    }

    @Test
    void testSetPriceToZero() {
        cart.setPrice(0.0);
        assertEquals(0.0, cart.getPrice(), 0.001);
        assertEquals(0.0, cart.calculateCartTotalValue(), 0.001);
    }

    @Test
    void testSetPriceNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            cart.setPrice(-5.0);
        }, "setPrice should throw IllegalArgumentException for negative price");
    }

    @Test
    void testSetPriceVeryLarge() {
        cart.setPrice(999999.99);
        assertEquals(999999.99, cart.getPrice(), 0.001);
    }

    @Test
    void testSetQuantityValid() {
        cart.setQuantity(5);
        assertEquals(5, cart.getQuantity());
    }

    @Test
    void testSetQuantityToZero() {
        cart.setQuantity(0);
        assertEquals(0, cart.getQuantity());
        assertEquals(0.0, cart.calculateCartTotalValue(), 0.001);
    }

    @Test
    void testSetQuantityNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            cart.setQuantity(-1);
        }, "setQuantity should throw IllegalArgumentException for negative quantity");
    }

    @Test
    void testSetQuantityVeryLarge() {
        cart.setQuantity(1000);
        assertEquals(1000, cart.getQuantity());
    }

    @Test
    void testCalculateCartTotalValue() {
        Cart testCart = new Cart(testUserId, testProductId, 10.50, 3);
        assertEquals(31.50, testCart.calculateCartTotalValue(), 0.001);
    }

    @Test
    void testCalculateCartTotalValueWithZeroPrice() {
        Cart testCart = new Cart(testUserId, testProductId, 0.0, 5);
        assertEquals(0.0, testCart.calculateCartTotalValue(), 0.001);
    }

    @Test
    void testCalculateCartTotalValueWithZeroQuantity() {
        Cart testCart = new Cart(testUserId, testProductId, 10.0, 0);
        assertEquals(0.0, testCart.calculateCartTotalValue(), 0.001);
    }

    @Test
    void testCalculateCartTotalValueWithLargeValues() {
        Cart testCart = new Cart(testUserId, testProductId, 99.99, 100);
        assertEquals(9999.0, testCart.calculateCartTotalValue(), 0.001);
    }

    @Test
    void testCalculateCartTotalValueAfterPriceChange() {
        cart.setPrice(20.0);
        assertEquals(60.0, cart.calculateCartTotalValue(), 0.001);
    }

    @Test
    void testCalculateCartTotalValueAfterQuantityChange() {
        cart.setQuantity(5);
        assertEquals(52.50, cart.calculateCartTotalValue(), 0.001);
    }

    @Test
    void testToString() {
        UUID testCartId = UUID.randomUUID();
        String userId = UUID.randomUUID().toString();
        String productId = UUID.randomUUID().toString();
        Cart testCart = new Cart(testCartId, userId, productId, 25.50, 2);
        String toString = testCart.toString();

        assertTrue(toString.contains("cartId="));
        assertTrue(toString.contains(testCartId.toString()));
        assertTrue(toString.contains("userId="));
        assertTrue(toString.contains(userId));
        assertTrue(toString.contains("productId="));
        assertTrue(toString.contains(productId));
        assertTrue(toString.contains("price=25.5"));
        assertTrue(toString.contains("quantity=2"));
        assertTrue(toString.contains("totalCartValue=51.0"));
        assertTrue(toString.startsWith("Cart{"));
    }

    @Test
    void testToStringWithZeroValues() {
        Cart testCart = new Cart(testUserId, testProductId, 0.0, 0);
        String toString = testCart.toString();

        assertTrue(toString.contains("price=0.0"));
        assertTrue(toString.contains("quantity=0"));
        assertTrue(toString.contains("totalCartValue=0.0"));
    }

    @Test
    void testToStringWithNullUserId() {
        Cart testCart = new Cart();
        testCart.setUserId(null);
        String toString = testCart.toString();

        assertTrue(toString.contains("userId='null'"));
    }

    @Test
    void testToStringWithNullProductId() {
        Cart testCart = new Cart();
        testCart.setProductId(null);
        String toString = testCart.toString();

        assertTrue(toString.contains("productId='null'"));
    }
}
