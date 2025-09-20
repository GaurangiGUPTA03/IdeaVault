package com.amdocs.IdeaVault.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginRequestTest {

    @Test
    void testGettersAndSetters() {
        LoginRequest loginRequest = new LoginRequest();

        // Set values
        loginRequest.setEmailOrUsername("testuser@example.com");
        loginRequest.setPassword("mySecretPassword");

        // Assert getters return the correct values
        assertEquals("testuser@example.com", loginRequest.getEmailOrUsername());
        assertEquals("mySecretPassword", loginRequest.getPassword());
    }
}
