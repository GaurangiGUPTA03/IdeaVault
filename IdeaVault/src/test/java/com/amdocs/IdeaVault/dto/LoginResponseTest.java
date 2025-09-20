package com.amdocs.IdeaVault.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginResponseTest {

    @Test
    void testConstructorAndGetters() {
        // Create instance using constructor
        LoginResponse response = new LoginResponse("Login successful", "ADMIN");

        // Verify getters
        assertEquals("Login successful", response.getMessage());
        assertEquals("ADMIN", response.getRole());
    }

    @Test
    void testSetters() {
        // Create instance
        LoginResponse response = new LoginResponse("Initial message", "USER");

        // Update values using setters
        response.setMessage("Updated message");
        response.setRole("ADMIN");

        // Verify updated values
        assertEquals("Updated message", response.getMessage());
        assertEquals("ADMIN", response.getRole());
    }
}
