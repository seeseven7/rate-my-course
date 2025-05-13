package edu.vassar.cmpu203.rate_my_course.model;

import edu.vassar.cmpu203.rate_my_course.controller.model.AuthKey;
import org.junit.Test;
import java.util.Map;
import static org.junit.Assert.*;

public class AuthKeyTest {

    /**
     * Tests password validation for correct and incorrect passwords.
     */
    @Test
    public void testValidatePassword() {
        AuthKey key = new AuthKey("mySecret");
        assertTrue(key.validatePassword("mySecret"));
        assertFalse(key.validatePassword("wrong"));
    }

    /**
     * Tests that different salts are generated for different AuthKey objects.
     */
    @Test
    public void testSaltAndKeyUniqueness() {
        AuthKey key1 = new AuthKey("password");
        AuthKey key2 = new AuthKey("password");
        // even with the same password, salt (lol) and key should differ
        assertNotEquals(key1.toMap().get("salt"), key2.toMap().get("salt"));
        assertNotEquals(key1.toMap().get("key"), key2.toMap().get("key"));
    }

    /**
     * Tests the toMap and fromMap methods for correct serialization and deserialization.
     */
    @Test
    public void testToMapAndFromMap() {
        AuthKey key = new AuthKey("testpass");
        Map<String, Object> map = key.toMap();
        AuthKey restored = AuthKey.fromMap(map);
        assertTrue(restored.validatePassword("testpass"));
        assertEquals(map.get("salt"), restored.toMap().get("salt"));
        assertEquals(map.get("key"), restored.toMap().get("key"));
    }
} 