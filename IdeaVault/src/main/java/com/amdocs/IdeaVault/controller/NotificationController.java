package com.amdocs.IdeaVault.controller;

import com.amdocs.IdeaVault.model.Notification;
import com.amdocs.IdeaVault.model.User;
import com.amdocs.IdeaVault.repository.NotificationRepository;
import com.amdocs.IdeaVault.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class NotificationController {

	@Autowired
	private NotificationRepository notificationRepository;

	@Autowired
	private UserRepository userRepository;

	@GetMapping("/notifications")
	public ResponseEntity<?> getUserNotifications(HttpSession session) {
		String userEmail = (String) session.getAttribute("userEmail");
		if (userEmail == null) {
			return ResponseEntity.status(401).body("User not logged in");
		}
		User user = userRepository.findByEmail(userEmail);
		if (user == null) {
			return ResponseEntity.status(404).body("User not found");
		}
		List<Notification> notifications = notificationRepository.findByUserOrderByCreatedAtDesc(user);
		return ResponseEntity.ok(notifications);
	}
}
