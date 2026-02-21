package com.expresscom.Products;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ProductTest {

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product(UUID.randomUUID(), "Laptop", 999.99);
    }

    @Test
    void testConstructor() {
        UUID testUUID = UUID.randomUUID();
        Product newProduct = new Product(testUUID, "Mouse", 29.99);
        assertEquals(testUUID, newProduct.getId());
        assertEquals("Mouse", newProduct.getProductName());
        assertEquals(29.99, newProduct.getPrice(), 0.001);
    }

    @Test
    void testConstructorWithZeroPrice() {
        UUID testUUID = UUID.randomUUID();
        Product freeProduct = new Product(testUUID, "Free Item", 0.0);
        assertEquals(0.0, freeProduct.getPrice(), 0.001);
        assertEquals("Free Item", freeProduct.getProductName());
    }

    @Test
    void testConstructorWithNegativePrice() {
        UUID testUUID = UUID.randomUUID();
        assertThrows(IllegalArgumentException.class, () -> {
            new Product(testUUID, "Invalid Product", -10.0);
        }, "Constructor should throw IllegalArgumentException for negative price");
    }

    @Test
    void testGetId() {
        assertNotNull(product.getId());
        assertTrue(product.getId() instanceof UUID);
    }

    @Test
    void testUniqueIds() {
        Product product1 = new Product(UUID.randomUUID(), "Product1", 100.0);
        Product product2 = new Product(UUID.randomUUID(), "Product2", 200.0);
        assertNotEquals(product1.getId(), product2.getId(), "Each product should have a unique UUID");
    }

    @Test
    void testGetProductName() {
        assertEquals("Laptop", product.getProductName());
    }

    @Test
    void testGetPrice() {
        assertEquals(999.99, product.getPrice(), 0.001);
    }

    @Test
    void testSetProductName() {
        product.setProductName("Gaming Laptop");
        assertEquals("Gaming Laptop", product.getProductName());
    }

    @Test
    void testSetProductNameToNull() {
        product.setProductName(null);
        assertNull(product.getProductName());
    }

    @Test
    void testSetProductNameToEmpty() {
        product.setProductName("");
        assertEquals("", product.getProductName());
    }

    @Test
    void testSetPriceValid() {
        product.setPrice(1299.99);
        assertEquals(1299.99, product.getPrice(), 0.001);
    }

    @Test
    void testSetPriceToZero() {
        product.setPrice(0.0);
        assertEquals(0.0, product.getPrice(), 0.001);
    }

    @Test
    void testSetPriceNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            product.setPrice(-10.0);
        }, "setPrice should throw IllegalArgumentException for negative price");
    }

    @Test
    void testSetPriceVerySmallPositive() {
        product.setPrice(0.01);
        assertEquals(0.01, product.getPrice(), 0.001);
    }

    @Test
    void testSetPriceVeryLarge() {
        product.setPrice(999999.99);
        assertEquals(999999.99, product.getPrice(), 0.001);
    }

    @Test
    void testToString() {
        UUID testUUID = UUID.randomUUID();
        Product testProduct = new Product(testUUID, "Test Product", 50.0);
        String toString = testProduct.toString();

        assertTrue(toString.contains("id="));
        assertTrue(toString.contains(testUUID.toString()));
        assertTrue(toString.contains("Test Product"));
        assertTrue(toString.contains("50.0"));
        assertTrue(toString.startsWith("Product{"));
    }

    @Test
    void testToStringWithNullProductName() {
        UUID testUUID = UUID.randomUUID();
        Product testProduct = new Product(testUUID, null, 100.0);
        testProduct.setProductName(null);
        String toString = testProduct.toString();

        assertTrue(toString.contains("id="));
        assertTrue(toString.contains(testUUID.toString()));
        assertTrue(toString.contains("price=100.0"));
        assertTrue(toString.startsWith("Product{"));
    }

    @Test
    void testToStringWithZeroPrice() {
        UUID testUUID = UUID.randomUUID();
        Product testProduct = new Product(testUUID, "Free Item", 0.0);
        String toString = testProduct.toString();

        assertTrue(toString.contains("price=0.0"));
        assertTrue(toString.contains("Free Item"));
    }
}
