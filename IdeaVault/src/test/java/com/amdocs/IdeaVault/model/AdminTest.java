package com.amdocs.IdeaVault.model;

import org.junit.jupiter.api.Test;
import java.sql.Timestamp;

import static org.junit.jupiter.api.Assertions.*;

class AdminTest {

    @Test
    void testGettersAndSetters() {
        Admin admin = new Admin();

        Long id = 1L;
        String username = "adminUser";
        String password = "securePass";
        Timestamp createdAt = new Timestamp(System.currentTimeMillis());

        admin.setAdminId(id);
        admin.setUsername(username);
        admin.setPassword(password);
        admin.setCreatedAt(createdAt);

        assertEquals(id, admin.getAdminId());
        assertEquals(username, admin.getUsername());
        assertEquals(password, admin.getPassword());
        assertEquals(createdAt, admin.getCreatedAt());
    }

    @Test
    void testEmptyObjectDefaults() {
        Admin admin = new Admin();

        assertNull(admin.getAdminId());
        assertNull(admin.getUsername());
        assertNull(admin.getPassword());
        assertNull(admin.getCreatedAt());
    }
}
