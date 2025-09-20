package com.amdocs.IdeaVault.service;

import com.amdocs.IdeaVault.model.Investor;
import com.amdocs.IdeaVault.repository.InvestorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InvestorService {

    @Autowired
    private InvestorRepository investorRepository;

    public String registerInvestor(Investor investor) {
        if (investorRepository.existsByEmail(investor.getEmail())) {
            return "Email already registered!";
        }
        investorRepository.save(investor);
        return "Investor registered successfully!";
    }
    
 // Add this method to find investor by email 
    public Investor findByEmail(String email) {
        return investorRepository.findByEmail(email);
    }
}
