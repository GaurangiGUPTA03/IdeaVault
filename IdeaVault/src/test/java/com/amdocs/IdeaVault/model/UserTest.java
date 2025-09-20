package com.amdocs.IdeaVault.model;

import org.junit.jupiter.api.Test;

import java.sql.Timestamp;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testGettersAndSetters() {
        User user = new User();

        Long userId = 1L;
        String name = "Alice";
        String email = "alice@example.com";
        String password = "securePass123";
        String skills = "Java, Spring Boot";
        String interests = "AI, ML";
        String experience = "2 years software development";
        String profilePicture = "profile.jpg";
        Timestamp createdAt = new Timestamp(System.currentTimeMillis());

        user.setUser_id(userId);
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setSkills(skills);
        user.setInterests(interests);
        user.setExperience(experience);
        user.setProfile_picture(profilePicture);
        user.setCreated_at(createdAt);

        assertEquals(userId, user.getUser_id());
        assertEquals(name, user.getName());
        assertEquals(email, user.getEmail());
        assertEquals(password, user.getPassword());
        assertEquals(skills, user.getSkills());
        assertEquals(interests, user.getInterests());
        assertEquals(experience, user.getExperience());
        assertEquals(profilePicture, user.getProfile_picture());
        assertEquals(createdAt, user.getCreated_at());
    }

    @Test
    void testAllArgsConstructor() {
        Timestamp createdAt = new Timestamp(System.currentTimeMillis());
        User user = new User(
                2L,
                "Bob",
                "bob@example.com",
                "pass123",
                "Python, Django",
                "Blockchain",
                "5 years in backend development",
                "bob.png",
                createdAt
        );

        assertEquals(2L, user.getUser_id());
        assertEquals("Bob", user.getName());
        assertEquals("bob@example.com", user.getEmail());
        assertEquals("pass123", user.getPassword());
        assertEquals("Python, Django", user.getSkills());
        assertEquals("Blockchain", user.getInterests());
        assertEquals("5 years in backend development", user.getExperience());
        assertEquals("bob.png", user.getProfile_picture());
        assertEquals(createdAt, user.getCreated_at());
    }

    @Test
    void testToString() {
        Timestamp createdAt = new Timestamp(System.currentTimeMillis());
        User user = new User(
                3L,
                "Charlie",
                "charlie@example.com",
                "charliePass",
                "C++, SQL",
                "Cloud Computing",
                "Internship experience",
                "charlie.jpg",
                createdAt
        );

        String toString = user.toString();

        assertTrue(toString.contains("Charlie"));
        assertTrue(toString.contains("charlie@example.com"));
        assertTrue(toString.contains("C++, SQL"));
        assertTrue(toString.contains("Cloud Computing"));
        assertTrue(toString.contains("Internship experience"));
        assertTrue(toString.contains("charlie.jpg"));
    }

    @Test
    void testDefaultValues() {
        User user = new User();

        assertNull(user.getUser_id());
        assertNull(user.getName());
        assertNull(user.getEmail());
        assertNull(user.getPassword());
        assertNull(user.getSkills());
        assertNull(user.getInterests());
        assertNull(user.getExperience());
        assertNull(user.getProfile_picture());
        assertNull(user.getCreated_at()); // DB sets this
    }
}