package com.debabrata.Users;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    private User user;

    @BeforeEach
    void setUp() {
        user = new User("John Doe", "john@example.com", 30);
    }

    @Test
    void testConstructor() {
        User newUser = new User("Jane Doe", "jane@example.com", 25);
        assertEquals("Jane Doe", newUser.getName());
        assertEquals("jane@example.com", newUser.getEmail());
        assertEquals(25, newUser.getAge());
    }

    @Test
    void testGetName() {
        assertEquals("John Doe", user.getName());
    }

    @Test
    void testGetEmail() {
        assertEquals("john@example.com", user.getEmail());
    }

    @Test
    void testGetAge() {
        assertEquals(30, user.getAge());
    }

    @Test
    void testSetName() {
        user.setName("Jane Doe");
        assertEquals("Jane Doe", user.getName());
    }

    @Test
    void testSetEmail() {
        user.setEmail("jane@example.com");
        assertEquals("jane@example.com", user.getEmail());
    }

    @Test
    void testSetAgeValid() {
        user.setAge(25);
        assertEquals(25, user.getAge());
    }

    @Test
    void testSetAgeValidRange() {
        user.setAge(50);
        assertEquals(50, user.getAge());
    }

    @Test
    void testSetAgeNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            user.setAge(-1);
        });
    }

    @Test
    void testSetAgeZero() {
        // According to the setter logic, age should not be set if it's 0
        user.setAge(0);
        // Age should remain unchanged (still 30 from setUp)
        assertEquals(30, user.getAge());
    }

    @Test
    void testSetAgeAbove100() {
        // According to the setter logic, age should not be set if it's >= 100
        user.setAge(100);
        // Age should remain unchanged (still 30 from setUp)
        assertEquals(30, user.getAge());
    }

    @Test
    void testIsAdultTrue() {
        User adultUser = new User("Adult", "adult@example.com", 18);
        assertTrue(adultUser.isAdult());
        
        User olderAdult = new User("Older", "older@example.com", 25);
        assertTrue(olderAdult.isAdult());
    }

    @Test
    void testIsAdultFalse() {
        User minorUser = new User("Minor", "minor@example.com", 17);
        assertFalse(minorUser.isAdult());
        
        User childUser = new User("Child", "child@example.com", 10);
        assertFalse(childUser.isAdult());
    }

    @Test
    void testCreateGuest() {
        User guest = User.createGuest();
        assertNotNull(guest);
        assertEquals("Guest", guest.getName());
        assertEquals("guest@example.com", guest.getEmail());
        assertEquals(0, guest.getAge());
    }

    @Test
    void testToString() {
        String toString = user.toString();
        assertTrue(toString.contains("John Doe"));
        assertTrue(toString.contains("john@example.com"));
        assertTrue(toString.contains("30"));
        assertTrue(toString.startsWith("User{"));
    }

    @Test
    void testCreateGuestIsNotAdult() {
        User guest = User.createGuest();
        assertFalse(guest.isAdult());
    }
}

