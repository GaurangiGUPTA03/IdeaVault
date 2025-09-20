package com.amdocs.IdeaVault.controller;

import com.amdocs.IdeaVault.model.User;
import com.amdocs.IdeaVault.model.Investor;
import com.amdocs.IdeaVault.service.UserService;

import jakarta.servlet.http.HttpSession;

import com.amdocs.IdeaVault.service.InvestorService;
import com.amdocs.IdeaVault.service.AuthService;
import com.amdocs.IdeaVault.dto.LoginRequest;
import com.amdocs.IdeaVault.dto.LoginResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api")
public class UserController {

	@Autowired
	private UserService userService;

	@Autowired
	private InvestorService investorService;

	@Autowired
	private AuthService authService;

	// Register User
	@PostMapping("/users/register")
	public String registerUser(@RequestBody User user) {
		return userService.registerUser(user);
	}

	// Login (with session)
	@PostMapping("/login")
	public LoginResponse login(@RequestBody LoginRequest request, HttpSession session) {
		LoginResponse response = authService.login(request);

		if (response.getRole() != null) {
			// store user info in session
			session.setAttribute("userRole", response.getRole());
			session.setAttribute("userEmail", request.getEmailOrUsername());
		}
		return response;
	}

	// Check if user is logged in
	@GetMapping("/check-login")
	public String checkLogin(HttpSession session) {
		if (session.getAttribute("userEmail") != null) {
			return "User logged in as " + session.getAttribute("userRole");
		}
		return "Not logged in";
	}

	// Get current user
	@GetMapping("/users/me")
	public ResponseEntity<User> getLoggedInUser(HttpSession session) {
		String userEmail = (String) session.getAttribute("userEmail");
		if (userEmail == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}
		User user = userService.findByEmail(userEmail);
		if (user == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(user);
	}

	// Logout
	@PostMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "Logged out successfully";
	}

	// Register Investor
	@PostMapping("/investors/register")
	public String registerInvestor(@RequestBody Investor investor) {
		return investorService.registerInvestor(investor);
	}

	// Update user profile
	@PutMapping("/users/{id}")
	public ResponseEntity<?> updateUserProfile(@PathVariable Long id, @RequestBody User updatedUser,
			HttpSession session) {
		String sessionEmail = (String) session.getAttribute("userEmail");
		if (sessionEmail == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not logged in.");
		}
		User existingUser = userService.findById(id); // You'll add this method below
		if (existingUser == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found.");
		}
		// Only allow user to edit own profile
		if (!existingUser.getEmail().equals(sessionEmail)) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied.");
		}

		// Update editable fields
		existingUser.setName(updatedUser.getName());
		existingUser.setSkills(updatedUser.getSkills());
		existingUser.setInterests(updatedUser.getInterests());
		existingUser.setExperience(updatedUser.getExperience());
		// Do NOT update email/password/profile_picture here for profile edit

		userService.saveUser(existingUser); // Use your service/repo save method

		return ResponseEntity.ok("Profile updated successfully.");
	}

	// for testing purpose
	@PutMapping("/users/test")
	public ResponseEntity<?> testPut() {
		return ResponseEntity.ok("PUT test endpoint reached");
	}

}
