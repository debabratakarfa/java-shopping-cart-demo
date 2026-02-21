package com.expresscom.Coupons;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CouponTest {

    private Coupon coupon;
    private String testName;
    private String testDescription;
    private String testCondition;
    private double testMinimumCartValue;
    private double testDiscountPercentage;

    @BeforeEach
    void setUp() {
        testName = "SAVE10";
        testDescription = "10% Discount Coupon";
        testCondition = "Get 10% off on your total purchase";
        testMinimumCartValue = 50.0;
        testDiscountPercentage = 10.0;
        coupon = new Coupon(testName, testDescription, testCondition, testMinimumCartValue, testDiscountPercentage);
    }

    @Test
    void testDefaultConstructor() {
        Coupon defaultCoupon = new Coupon();
        assertNotNull(defaultCoupon.getCouponId());
        assertEquals("", defaultCoupon.getName());
        assertEquals("", defaultCoupon.getDescription());
        assertEquals("", defaultCoupon.getCondition());
        assertEquals(0.0, defaultCoupon.getMinimumCartValue(), 0.001);
        assertEquals(0.0, defaultCoupon.getDiscountPercentage(), 0.001);
    }

    @Test
    void testConstructorWithFiveParameters() {
        String name = "SAVE20";
        String description = "20% Discount Coupon";
        String condition = "Get 20% off on your total purchase";
        double minimumCartValue = 100.0;
        double discountPercentage = 20.0;
        Coupon newCoupon = new Coupon(name, description, condition, minimumCartValue, discountPercentage);

        assertNotNull(newCoupon.getCouponId());
        assertEquals(name, newCoupon.getName());
        assertEquals(description, newCoupon.getDescription());
        assertEquals(condition, newCoupon.getCondition());
        assertEquals(minimumCartValue, newCoupon.getMinimumCartValue(), 0.001);
        assertEquals(discountPercentage, newCoupon.getDiscountPercentage(), 0.001);
    }

    @Test
    void testConstructorWithSixParameters() {
        UUID couponId = UUID.randomUUID();
        String name = "SAVE30";
        String description = "30% Discount Coupon";
        String condition = "Get 30% off on your total purchase";
        double minimumCartValue = 200.0;
        double discountPercentage = 30.0;
        Coupon newCoupon = new Coupon(couponId, name, description, condition, minimumCartValue, discountPercentage);

        assertEquals(couponId, newCoupon.getCouponId());
        assertEquals(name, newCoupon.getName());
        assertEquals(description, newCoupon.getDescription());
        assertEquals(condition, newCoupon.getCondition());
        assertEquals(minimumCartValue, newCoupon.getMinimumCartValue(), 0.001);
        assertEquals(discountPercentage, newCoupon.getDiscountPercentage(), 0.001);
    }

    @Test
    void testConstructorWithZeroMinimumCartValue() {
        Coupon freeCoupon = new Coupon(testName, testDescription, testCondition, 0.0, testDiscountPercentage);
        assertEquals(0.0, freeCoupon.getMinimumCartValue(), 0.001);
    }

    @Test
    void testConstructorWithNegativeMinimumCartValue() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Coupon(testName, testDescription, testCondition, -10.0, testDiscountPercentage);
        }, "Constructor should throw IllegalArgumentException for negative minimum cart value");
    }

    @Test
    void testConstructorWithNullName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Coupon(null, testDescription, testCondition, testMinimumCartValue, testDiscountPercentage);
        }, "Constructor should throw IllegalArgumentException for null name");
    }

    @Test
    void testConstructorWithNullDescription() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Coupon(testName, null, testCondition, testMinimumCartValue, testDiscountPercentage);
        }, "Constructor should throw IllegalArgumentException for null description");
    }

    @Test
    void testConstructorWithNullCondition() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Coupon(testName, testDescription, null, testMinimumCartValue, testDiscountPercentage);
        }, "Constructor should throw IllegalArgumentException for null condition");
    }

    @Test
    void testConstructorWithNullCouponId() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Coupon(null, testName, testDescription, testCondition, testMinimumCartValue, testDiscountPercentage);
        }, "Constructor should throw IllegalArgumentException for null coupon ID");
    }

    @Test
    void testGetCouponId() {
        assertNotNull(coupon.getCouponId());
        assertTrue(coupon.getCouponId() instanceof UUID);
    }

    @Test
    void testUniqueCouponIds() {
        Coupon coupon1 = new Coupon("SAVE1", "Test1", "Condition1", 10.0, 5.0);
        Coupon coupon2 = new Coupon("SAVE2", "Test2", "Condition2", 20.0, 10.0);
        assertNotEquals(coupon1.getCouponId(), coupon2.getCouponId(), "Each coupon should have a unique UUID");
    }

    @Test
    void testGetName() {
        assertEquals(testName, coupon.getName());
    }

    @Test
    void testGetDescription() {
        assertEquals(testDescription, coupon.getDescription());
    }

    @Test
    void testGetCondition() {
        assertEquals(testCondition, coupon.getCondition());
    }

    @Test
    void testGetMinimumCartValue() {
        assertEquals(testMinimumCartValue, coupon.getMinimumCartValue(), 0.001);
    }

    @Test
    void testSetName() {
        String newName = "SAVE15";
        coupon.setName(newName);
        assertEquals(newName, coupon.getName());
    }

    @Test
    void testSetNameToNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            coupon.setName(null);
        }, "setName should throw IllegalArgumentException for null name");
    }

    @Test
    void testSetNameToEmpty() {
        coupon.setName("");
        assertEquals("", coupon.getName());
    }

    @Test
    void testSetDescription() {
        String newDescription = "15% Discount Coupon";
        coupon.setDescription(newDescription);
        assertEquals(newDescription, coupon.getDescription());
    }

    @Test
    void testSetDescriptionToNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            coupon.setDescription(null);
        }, "setDescription should throw IllegalArgumentException for null description");
    }

    @Test
    void testSetDescriptionToEmpty() {
        coupon.setDescription("");
        assertEquals("", coupon.getDescription());
    }

    @Test
    void testSetCondition() {
        String newCondition = "Get 15% off on your total purchase";
        coupon.setCondition(newCondition);
        assertEquals(newCondition, coupon.getCondition());
    }

    @Test
    void testSetConditionToNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            coupon.setCondition(null);
        }, "setCondition should throw IllegalArgumentException for null condition");
    }

    @Test
    void testSetConditionToEmpty() {
        coupon.setCondition("");
        assertEquals("", coupon.getCondition());
    }

    @Test
    void testSetMinimumCartValueValid() {
        coupon.setMinimumCartValue(75.0);
        assertEquals(75.0, coupon.getMinimumCartValue(), 0.001);
    }

    @Test
    void testSetMinimumCartValueToZero() {
        coupon.setMinimumCartValue(0.0);
        assertEquals(0.0, coupon.getMinimumCartValue(), 0.001);
    }

    @Test
    void testSetMinimumCartValueNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            coupon.setMinimumCartValue(-5.0);
        }, "setMinimumCartValue should throw IllegalArgumentException for negative value");
    }

    @Test
    void testSetMinimumCartValueVeryLarge() {
        coupon.setMinimumCartValue(999999.99);
        assertEquals(999999.99, coupon.getMinimumCartValue(), 0.001);
    }

    @Test
    void testToString() {
        UUID testCouponId = UUID.randomUUID();
        String name = "SAVE25";
        String description = "25% Discount Coupon";
        String condition = "Get 25% off on your total purchase";
        double minimumCartValue = 150.0;
        double discountPercentage = 25.0;
        Coupon testCoupon = new Coupon(testCouponId, name, description, condition, minimumCartValue, discountPercentage);
        String toString = testCoupon.toString();

        assertTrue(toString.contains("couponId="));
        assertTrue(toString.contains(testCouponId.toString()));
        assertTrue(toString.contains("name="));
        assertTrue(toString.contains(name));
        assertTrue(toString.contains("description="));
        assertTrue(toString.contains(description));
        assertTrue(toString.contains("condition="));
        assertTrue(toString.contains(condition));
        assertTrue(toString.contains("minimumCartValue=" + minimumCartValue));
        assertTrue(toString.contains("discountPercentage=" + discountPercentage));
        assertTrue(toString.startsWith("Coupon{"));
    }

    @Test
    void testToStringWithZeroValues() {
        Coupon testCoupon = new Coupon("ZERO", "Zero Coupon", "No condition", 0.0, 0.0);
        String toString = testCoupon.toString();

        assertTrue(toString.contains("minimumCartValue=0.0"));
        assertTrue(toString.contains("discountPercentage=0.0"));
    }

    @Test
    void testToStringWithEmptyStrings() {
        Coupon testCoupon = new Coupon("", "", "", 0.0, 0.0);
        String toString = testCoupon.toString();

        assertTrue(toString.contains("name=''"));
        assertTrue(toString.contains("description=''"));
        assertTrue(toString.contains("condition=''"));
    }

    @Test
    void testCouponWithSpecialCharacters() {
        String specialName = "SAVE$10";
        String specialDescription = "Get $10 off! Special offer!";
        String specialCondition = "Valid for orders over $50. Limited time only!";
        Coupon specialCoupon = new Coupon(specialName, specialDescription, specialCondition, 50.0, 15.0);

        assertEquals(specialName, specialCoupon.getName());
        assertEquals(specialDescription, specialCoupon.getDescription());
        assertEquals(specialCondition, specialCoupon.getCondition());
    }

    @Test
    void testCouponWithLongStrings() {
        String longName = "VERYLONGCOUPONNAME1234567890";
        String longDescription = "This is a very long description for a coupon that contains many words and characters to test if the coupon can handle long text properly without any issues";
        String longCondition = "This coupon has very specific conditions that must be met in order to be applied to the cart including minimum purchase requirements and other restrictions";
        Coupon longCoupon = new Coupon(longName, longDescription, longCondition, 500.0, 25.0);

        assertEquals(longName, longCoupon.getName());
        assertEquals(longDescription, longCoupon.getDescription());
        assertEquals(longCondition, longCoupon.getCondition());
        assertEquals(500.0, longCoupon.getMinimumCartValue(), 0.001);
    }
}
