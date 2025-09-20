package com.amdocs.IdeaVault.controller;

import com.amdocs.IdeaVault.model.Investor;
import com.amdocs.IdeaVault.model.Idea;
import com.amdocs.IdeaVault.model.Notification;
import com.amdocs.IdeaVault.model.User;
import com.amdocs.IdeaVault.repository.InvestorRepository;
import com.amdocs.IdeaVault.repository.IdeaRepository;
import com.amdocs.IdeaVault.repository.NotificationRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/investments")
public class InvestmentController {

	@Autowired
	private IdeaRepository ideaRepository;

	@Autowired
	private InvestorRepository investorRepository;

	@Autowired
	private NotificationRepository notificationRepository;

	public static class InvestmentRequest {
		public Long ideaId;
		public Double amount;
		public String message;
	}

	@PostMapping("/submit")
	public ResponseEntity<?> submitInvestment(@RequestBody InvestmentRequest request, HttpSession session) {
		String investorEmail = (String) session.getAttribute("userEmail");
		if (investorEmail == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Investor not logged in");
		}
		Investor investor = investorRepository.findByEmail(investorEmail);
		if (investor == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Investor not found");
		}
		Optional<Idea> ideaOpt = ideaRepository.findById(request.ideaId);
		if (ideaOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Idea not found");
		}
		Idea idea = ideaOpt.get();



		// Create notification message
		String notificationMsg = String.format("Investor %s has submitted $%.2f in your idea \"%s\".",
				investor.getName(), request.amount, idea.getTitle());

		if (request.message != null && !request.message.isBlank()) {
			notificationMsg += " Message: " + request.message;
		}

		// Prepare and save notification to idea creator (user)
		Notification notification = new Notification();
		User creator = idea.getCreator();
		notification.setUser(creator);
		notification.setMessage(notificationMsg);
		notification.setIsRead(false);
		notificationRepository.save(notification);

		return ResponseEntity.ok("Investment submitted and notification sent");
	}

}
