package com.amdocs.IdeaVault.service;

import com.amdocs.IdeaVault.model.Idea;
import com.amdocs.IdeaVault.model.User;
import com.amdocs.IdeaVault.repository.IdeaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class IdeaServiceTest {

    @Mock
    private IdeaRepository ideaRepository;

    @InjectMocks
    private IdeaService ideaService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllIdeas() {
        Idea idea = new Idea();
        when(ideaRepository.findAll()).thenReturn(List.of(idea));

        List<Idea> ideas = ideaService.getAllIdeas();

        assertEquals(1, ideas.size());
        verify(ideaRepository, times(1)).findAll();
    }

    @Test
    void testGetIdeasByCreator() {
        User user = new User();
        Idea idea = new Idea();
        idea.setCreator(user);

        when(ideaRepository.findByCreator(user)).thenReturn(List.of(idea));

        List<Idea> ideas = ideaService.getIdeasByCreator(user);

        assertEquals(1, ideas.size());
        verify(ideaRepository, times(1)).findByCreator(user);
    }

    @Test
    void testGetIdeaById() {
        Idea idea = new Idea();
        idea.setIdeaId(1L);

        when(ideaRepository.findById(1L)).thenReturn(Optional.of(idea));

        Optional<Idea> found = ideaService.getIdeaById(1L);

        assertTrue(found.isPresent());
        assertEquals(1L, found.get().getIdeaId());
        verify(ideaRepository, times(1)).findById(1L);
    }

    @Test
    void testDeleteIdeaById_Success() {
        when(ideaRepository.existsById(1L)).thenReturn(true);

        boolean result = ideaService.deleteIdeaById(1L);

        assertTrue(result);
        verify(ideaRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteIdeaById_Failure() {
        when(ideaRepository.existsById(2L)).thenReturn(false);

        boolean result = ideaService.deleteIdeaById(2L);

        assertFalse(result);
        verify(ideaRepository, never()).deleteById(2L);
    }

    @Test
    void testSaveIdea() {
        Idea idea = new Idea();
        ideaService.saveIdea(idea);

        verify(ideaRepository, times(1)).save(idea);
    }
}