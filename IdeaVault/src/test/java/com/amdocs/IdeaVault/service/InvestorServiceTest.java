package com.amdocs.IdeaVault.service;

import com.amdocs.IdeaVault.model.Investor;
import com.amdocs.IdeaVault.repository.InvestorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class InvestorServiceTest {

    @Mock
    private InvestorRepository investorRepository;

    @InjectMocks
    private InvestorService investorService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegisterInvestor_Success() {
        Investor investor = new Investor();
        investor.setEmail("investor@example.com");

        when(investorRepository.existsByEmail("investor@example.com")).thenReturn(false);

        String result = investorService.registerInvestor(investor);

        assertEquals("Investor registered successfully!", result);
        verify(investorRepository, times(1)).save(investor);
    }

    @Test
    void testRegisterInvestor_EmailAlreadyExists() {
        Investor investor = new Investor();
        investor.setEmail("existing@example.com");

        when(investorRepository.existsByEmail("existing@example.com")).thenReturn(true);

        String result = investorService.registerInvestor(investor);

        assertEquals("Email already registered!", result);
        verify(investorRepository, never()).save(any());
    }

    @Test
    void testFindByEmail() {
        Investor investor = new Investor();
        investor.setEmail("findme@example.com");

        when(investorRepository.findByEmail("findme@example.com")).thenReturn(investor);

        Investor found = investorService.findByEmail("findme@example.com");

        assertEquals("findme@example.com", found.getEmail());
        verify(investorRepository, times(1)).findByEmail("findme@example.com");
    }
}
