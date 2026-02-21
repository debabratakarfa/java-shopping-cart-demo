package com.expresscom.Users;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UserTest {

    private User user;

    @BeforeEach
    void setUp() {
        user = new User(UUID.randomUUID(), "John Doe", "john@example.com", 30);
    }

    @Test
    void testConstructor() {
        UUID testUUID = UUID.randomUUID();
        User newUser = new User(testUUID, "Jane Doe", "jane@example.com", 25);
        assertEquals(testUUID, newUser.getId());
        assertEquals("Jane Doe", newUser.getName());
        assertEquals("jane@example.com", newUser.getEmail());
        assertEquals(25, newUser.getAge());
    }

    @Test
    void testConstructorWithUUID() {
        UUID testUUID = UUID.randomUUID();
        User newUser = new User(testUUID, "Jane Doe", "jane@example.com", 25);
        assertEquals(testUUID, newUser.getId());
        assertEquals("Jane Doe", newUser.getName());
        assertEquals("jane@example.com", newUser.getEmail());
        assertEquals(25, newUser.getAge());
    }

    @Test
    void testGetId() {
        assertNotNull(user.getId());
        assertTrue(user.getId() instanceof UUID);
    }

    @Test
    void testUniqueIds() {
        User user1 = new User(UUID.randomUUID(), "User1", "user1@example.com", 25);
        User user2 = new User(UUID.randomUUID(), "User2", "user2@example.com", 30);
        assertNotEquals(user1.getId(), user2.getId(), "Each user should have a unique UUID");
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
        User adultUser = new User(UUID.randomUUID(), "Adult", "adult@example.com", 18);
        assertTrue(adultUser.isAdult());

        User olderAdult = new User(UUID.randomUUID(), "Older", "older@example.com", 25);
        assertTrue(olderAdult.isAdult());
    }

    @Test
    void testIsAdultFalse() {
        User minorUser = new User(UUID.randomUUID(), "Minor", "minor@example.com", 17);
        assertFalse(minorUser.isAdult());

        User childUser = new User(UUID.randomUUID(), "Child", "child@example.com", 10);
        assertFalse(childUser.isAdult());
    }

    @Test
    void testCreateGuest() {
        User guest = User.createGuest();
        assertNotNull(guest);
        assertNotNull(guest.getId());
        assertEquals("Guest", guest.getName());
        assertEquals("guest@example.com", guest.getEmail());
        assertEquals(0, guest.getAge());
    }

    @Test
    void testToString() {
        String toString = user.toString();
        assertTrue(toString.contains("id="));
        assertTrue(toString.contains(user.getId().toString()));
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

    @Test
    void testNullAge() {
        User userWithNullAge = new User(UUID.randomUUID(), "Test", "test@example.com", null);
        assertNull(userWithNullAge.getAge());
        assertFalse(userWithNullAge.isAdult(), "User with null age should not be considered an adult");
    }
}
