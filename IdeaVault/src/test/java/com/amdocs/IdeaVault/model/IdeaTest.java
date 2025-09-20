package com.amdocs.IdeaVault.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class IdeaTest {

    @Test
    void testGettersAndSetters() {
        Idea idea = new Idea();

        Long ideaId = 100L;
        User creator = new User();  // Assuming you already have a User class
        creator.setEmail("creator@test.com");
        String title = "AI Powered Healthcare";
        String description = "An idea to use AI for better healthcare predictions.";
        String tags = "AI,Healthcare,Innovation";
        String documentPath = "/docs/healthcare.pdf";
        String documentName = "healthcare.pdf";
        LocalDateTime createdAt = LocalDateTime.now();

        idea.setIdeaId(ideaId);
        idea.setCreator(creator);
        idea.setTitle(title);
        idea.setDescription(description);
        idea.setTags(tags);
        idea.setDocumentPath(documentPath);
        idea.setDocumentName(documentName);

        // Validate setters/getters
        assertEquals(ideaId, idea.getIdeaId());
        assertEquals(creator, idea.getCreator());
        assertEquals(title, idea.getTitle());
        assertEquals(description, idea.getDescription());
        assertEquals(tags, idea.getTags());
        assertEquals(documentPath, idea.getDocumentPath());
        assertEquals(documentName, idea.getDocumentName());

        // createdAt has no setter, but we can still check default state (null initially)
        assertNull(idea.getCreatedAt());
    }

    @Test
    void testEmptyObjectDefaults() {
        Idea idea = new Idea();

        assertNull(idea.getIdeaId());
        assertNull(idea.getCreator());
        assertNull(idea.getTitle());
        assertNull(idea.getDescription());
        assertNull(idea.getTags());
        assertNull(idea.getDocumentPath());
        assertNull(idea.getDocumentName());
        assertNull(idea.getCreatedAt());  // DB should handle this
    }
}
