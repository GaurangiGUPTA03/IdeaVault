package com.amdocs.IdeaVault.controller;

import com.amdocs.IdeaVault.model.Investor;
import com.amdocs.IdeaVault.service.InvestorService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.amdocs.IdeaVault.service.InvestorService;
import com.amdocs.IdeaVault.model.Investor;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class InvestorController {
	@Autowired
	private InvestorService investorService;

	// to test:
	@GetMapping("/investors/test")
	public ResponseEntity<String> test() {
		return ResponseEntity.ok("Investor API controller is working");
	}

	@GetMapping("/investors/me")
	public ResponseEntity<Investor> getLoggedInInvestor(HttpSession session) {
		String investorEmail = (String) session.getAttribute("investorEmail");
		if (investorEmail == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
		}

		Investor investor = investorService.findByEmail(investorEmail);
		if (investor == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(investor);
	}

}
