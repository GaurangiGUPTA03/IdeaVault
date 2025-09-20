package com.amdocs.IdeaVault.model;

import org.junit.jupiter.api.Test;

import java.sql.Timestamp;

import static org.junit.jupiter.api.Assertions.*;

class NotificationTest {

    @Test
    void testGettersAndSetters() {
        Notification notification = new Notification();

        Long id = 101L;
        User user = new User();  // Dummy User object
        user.setEmail("user@test.com");
        String message = "Your idea has received new feedback!";
        Boolean isRead = true;
        Timestamp createdAt = new Timestamp(System.currentTimeMillis());

        notification.setNotification_id(id);
        notification.setUser(user);
        notification.setMessage(message);
        notification.setIsRead(isRead);
        notification.setCreatedAt(createdAt);

        assertEquals(id, notification.getNotification_id());
        assertEquals(user, notification.getUser());
        assertEquals(message, notification.getMessage());
        assertEquals(isRead, notification.getIsRead());
        assertEquals(createdAt, notification.getCreatedAt());
    }

    @Test
    void testDefaultValues() {
        Notification notification = new Notification();

        // By default, everything is null except isRead
        assertNull(notification.getNotification_id());
        assertNull(notification.getUser());
        assertNull(notification.getMessage());
        assertNotNull(notification.getIsRead()); // default = false
        assertFalse(notification.getIsRead());
        assertNull(notification.getCreatedAt()); // DB sets this
    }
}