package com.amdocs.IdeaVault.service;

import com.amdocs.IdeaVault.model.User;
import com.amdocs.IdeaVault.model.Investor;
import com.amdocs.IdeaVault.model.Admin;
import com.amdocs.IdeaVault.repository.UserRepository;
import com.amdocs.IdeaVault.repository.InvestorRepository;
import com.amdocs.IdeaVault.repository.AdminRepository;
import com.amdocs.IdeaVault.dto.LoginRequest;
import com.amdocs.IdeaVault.dto.LoginResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private InvestorRepository investorRepository;

	@Autowired
	private AdminRepository adminRepository;

	public LoginResponse login(LoginRequest request) {

		// Check Admin (login with username)
		Admin admin = adminRepository.findAll().stream()
				.filter(a -> a.getUsername().equals(request.getEmailOrUsername())
						&& a.getPassword().equals(request.getPassword()))
				.findFirst().orElse(null);
		if (admin != null) {
			return new LoginResponse("Login successful", "Admin");
		}

		// Check User (login with email)
		User user = userRepository.findAll().stream().filter(
				u -> u.getEmail().equals(request.getEmailOrUsername()) && u.getPassword().equals(request.getPassword()))
				.findFirst().orElse(null);
		if (user != null) {
			return new LoginResponse("Login successful", "User");
		}

		// Check Investor (login with email)
		Investor investor = investorRepository.findAll().stream().filter(
				i -> i.getEmail().equals(request.getEmailOrUsername()) && i.getPassword().equals(request.getPassword()))
				.findFirst().orElse(null);
		if (investor != null) {
			return new LoginResponse("Login successful", "Investor");
		}

		// Invalid credentials
		return new LoginResponse("Invalid credentials", null);
	}
}
