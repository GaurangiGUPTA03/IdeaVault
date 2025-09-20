package com.amdocs.IdeaVault.service;

import com.amdocs.IdeaVault.model.User;
import com.amdocs.IdeaVault.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegisterUser_Success() {
        User user = new User();
        user.setEmail("user@example.com");

        when(userRepository.existsByEmail("user@example.com")).thenReturn(false);

        String result = userService.registerUser(user);

        assertEquals("User registered successfully!", result);
        verify(userRepository, times(1)).save(user);
    }

    @Test
    void testRegisterUser_EmailAlreadyExists() {
        User user = new User();
        user.setEmail("existing@example.com");

        when(userRepository.existsByEmail("existing@example.com")).thenReturn(true);

        String result = userService.registerUser(user);

        assertEquals("Email already registered!", result);
        verify(userRepository, never()).save(any());
    }

    @Test
    void testFindByEmail() {
        User user = new User();
        user.setEmail("findme@example.com");

        when(userRepository.findByEmail("findme@example.com")).thenReturn(user);

        User found = userService.findByEmail("findme@example.com");

        assertEquals("findme@example.com", found.getEmail());
        verify(userRepository, times(1)).findByEmail("findme@example.com");
    }

    @Test
    void testFindById_Found() {
        User user = new User();
        user.setUser_id(1L); // <- Set the ID
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        User found = userService.findById(1L);

        assertNotNull(found);
        assertEquals(1L, found.getUser_id()); // Now it passes
        verify(userRepository, times(1)).findById(1L);
    }


    @Test
    void testFindById_NotFound() {
        when(userRepository.findById(2L)).thenReturn(Optional.empty());

        User found = userService.findById(2L);

        assertNull(found);
        verify(userRepository, times(1)).findById(2L);
    }

    @Test
    void testSaveUser() {
        User user = new User();
        userService.saveUser(user);

        verify(userRepository, times(1)).save(user);
    }
}