package com.amdocs.IdeaVault.model;

import org.junit.jupiter.api.Test;

import java.sql.Timestamp;

import static org.junit.jupiter.api.Assertions.*;

class InvestorTest {

    @Test
    void testGettersAndSetters() {
        Investor investor = new Investor();

        Long investorId = 1L;
        String name = "John Doe";
        String email = "john.doe@example.com";
        String password = "securePassword";
        String expertise = "Fintech";
        String contactInfo = "9876543210";
        String profilePicture = "/images/john.png";
        Timestamp createdAt = new Timestamp(System.currentTimeMillis());

        investor.setInvestorId(investorId);
        investor.setName(name);
        investor.setEmail(email);
        investor.setPassword(password);
        investor.setExpertise(expertise);
        investor.setContactInfo(contactInfo);
        investor.setProfilePicture(profilePicture);
        investor.setCreatedAt(createdAt);

        assertEquals(investorId, investor.getInvestorId());
        assertEquals(name, investor.getName());
        assertEquals(email, investor.getEmail());
        assertEquals(password, investor.getPassword());
        assertEquals(expertise, investor.getExpertise());
        assertEquals(contactInfo, investor.getContactInfo());
        assertEquals(profilePicture, investor.getProfilePicture());
        assertEquals(createdAt, investor.getCreatedAt());
    }

    @Test
    void testEmptyObjectDefaults() {
        Investor investor = new Investor();

        assertNull(investor.getInvestorId());
        assertNull(investor.getName());
        assertNull(investor.getEmail());
        assertNull(investor.getPassword());
        assertNull(investor.getExpertise());
        assertNull(investor.getContactInfo());
        assertNull(investor.getProfilePicture());
        assertNull(investor.getCreatedAt());
    }
}