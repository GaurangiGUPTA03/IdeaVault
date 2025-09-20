package com.amdocs.IdeaVault.service;

import com.amdocs.IdeaVault.dto.LoginRequest;
import com.amdocs.IdeaVault.dto.LoginResponse;
import com.amdocs.IdeaVault.model.Admin;
import com.amdocs.IdeaVault.model.User;
import com.amdocs.IdeaVault.model.Investor;
import com.amdocs.IdeaVault.repository.AdminRepository;
import com.amdocs.IdeaVault.repository.UserRepository;
import com.amdocs.IdeaVault.repository.InvestorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private InvestorRepository investorRepository;

    @Mock
    private AdminRepository adminRepository;

    @InjectMocks
    private AuthService authService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAdminLoginSuccess() {
        Admin admin = new Admin();
        admin.setUsername("admin1");
        admin.setPassword("pass123");

        when(adminRepository.findAll()).thenReturn(List.of(admin));

        LoginRequest request = new LoginRequest();
        request.setEmailOrUsername("admin1");
        request.setPassword("pass123");

        LoginResponse response = authService.login(request);

        assertEquals("Login successful", response.getMessage());
        assertEquals("Admin", response.getRole());
    }

    @Test
    void testUserLoginSuccess() {
        User user = new User();
        user.setEmail("user@example.com");
        user.setPassword("userpass");

        when(userRepository.findAll()).thenReturn(List.of(user));

        LoginRequest request = new LoginRequest();
        request.setEmailOrUsername("user@example.com");
        request.setPassword("userpass");

        LoginResponse response = authService.login(request);

        assertEquals("Login successful", response.getMessage());
        assertEquals("User", response.getRole());
    }

    @Test
    void testInvestorLoginSuccess() {
        Investor investor = new Investor();
        investor.setEmail("investor@example.com");
        investor.setPassword("investpass");

        when(investorRepository.findAll()).thenReturn(List.of(investor));

        LoginRequest request = new LoginRequest();
        request.setEmailOrUsername("investor@example.com");
        request.setPassword("investpass");

        LoginResponse response = authService.login(request);

        assertEquals("Login successful", response.getMessage());
        assertEquals("Investor", response.getRole());
    }

    @Test
    void testInvalidLogin() {
        when(adminRepository.findAll()).thenReturn(Collections.emptyList());
        when(userRepository.findAll()).thenReturn(Collections.emptyList());
        when(investorRepository.findAll()).thenReturn(Collections.emptyList());

        LoginRequest request = new LoginRequest();
        request.setEmailOrUsername("wrong@example.com");
        request.setPassword("wrongpass");

        LoginResponse response = authService.login(request);

        assertEquals("Invalid credentials", response.getMessage());
        assertEquals(null, response.getRole());
    }
}