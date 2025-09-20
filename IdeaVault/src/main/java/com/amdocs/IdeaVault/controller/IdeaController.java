package com.amdocs.IdeaVault.controller;

import com.amdocs.IdeaVault.model.Idea;
import com.amdocs.IdeaVault.model.User;
import com.amdocs.IdeaVault.repository.IdeaRepository;
import com.amdocs.IdeaVault.repository.UserRepository;
import com.amdocs.IdeaVault.service.IdeaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.util.*;

@RestController
@RequestMapping("/api/ideas")
public class IdeaController {

	@Autowired
	private IdeaService ideaService;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private IdeaRepository ideaRepository;

	@Value("${file.upload-dir}")
	private String uploadDir;

	// Get all ideas
	@GetMapping
	public List<Idea> getAllIdeas() {
		return ideaService.getAllIdeas();
	}

	// Get idea details by id
	@GetMapping("/{id}")
	public ResponseEntity<Idea> getIdeaById(@PathVariable Long id) {
		Optional<Idea> ideaOpt = ideaService.getIdeaById(id);
		return ideaOpt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	// Get ideas by userId
	@GetMapping("/by-user/{userId}")
	public List<Idea> getIdeasByUser(@PathVariable Long userId) {
		Optional<User> userOpt = userRepository.findById(userId);
		return userOpt.map(ideaService::getIdeasByCreator).orElseGet(List::of);
	}

	// Submit new idea with optional document upload
	@PostMapping
	public ResponseEntity<Map<String, String>> submitIdea(HttpSession session, @RequestParam String title,
			@RequestParam String description, @RequestParam(required = false) String tags,
			@RequestParam(required = false) MultipartFile document) {

		Map<String, String> response = new HashMap<>();
		try {
			String userEmail = (String) session.getAttribute("userEmail");
			if (userEmail == null) {
				response.put("message", "User not logged in.");
				return ResponseEntity.status(401).body(response);
			}

			User user = userRepository.findByEmail(userEmail);
			if (user == null) {
				response.put("message", "User not found.");
				return ResponseEntity.status(404).body(response);
			}

			Idea idea = new Idea();
			idea.setCreator(user);
			idea.setTitle(title);
			idea.setDescription(description);
			idea.setTags(tags);

			if (document != null && !document.isEmpty()) {
				File uploadFolder = new File(uploadDir);
				if (!uploadFolder.exists())
					uploadFolder.mkdirs();

				String originalFileName = document.getOriginalFilename();
				String filePath = uploadDir + File.separator + System.currentTimeMillis() + "_" + originalFileName;
				File dest = new File(filePath);
				document.transferTo(dest);

				idea.setDocumentName(originalFileName);
				idea.setDocumentPath(dest.getAbsolutePath());
			}

			ideaRepository.save(idea);
			response.put("message", "Idea submitted successfully!");
			return ResponseEntity.ok(response);

		} catch (IOException e) {
			response.put("message", "Failed to upload document.");
			return ResponseEntity.status(500).body(response);
		} catch (Exception e) {
			response.put("message", "Failed to submit idea.");
			return ResponseEntity.status(500).body(response);
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteIdea(@PathVariable Long id, HttpSession session) {
		boolean deleted = ideaService.deleteIdeaById(id);
		if (deleted) {
			return ResponseEntity.ok().body(java.util.Map.of("message", "Idea deleted successfully"));
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(java.util.Map.of("message", "Idea not found"));
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updateIdea(@PathVariable Long id, @RequestParam String title,
			@RequestParam String description, @RequestParam(required = false) String tags,
			@RequestParam(required = false) MultipartFile document, HttpSession session) {

		String userEmail = (String) session.getAttribute("userEmail");
		if (userEmail == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not logged in.");
		}

		Optional<Idea> ideaOpt = ideaService.getIdeaById(id);
		if (ideaOpt.isEmpty()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Idea not found.");
		}

		Idea idea = ideaOpt.get();

		// Check idea belongs to logged-in user
		if (!idea.getCreator().getEmail().equals(userEmail)) {
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Not authorized to edit this idea.");
		}

		idea.setTitle(title);
		idea.setDescription(description);
		idea.setTags(tags);

		try {
			if (document != null && !document.isEmpty()) {
				File uploadFolder = new File(uploadDir);
				if (!uploadFolder.exists())
					uploadFolder.mkdirs();

				String originalFileName = document.getOriginalFilename();
				String filePath = uploadDir + File.separator + System.currentTimeMillis() + "_" + originalFileName;
				File dest = new File(filePath);
				document.transferTo(dest);

				idea.setDocumentName(originalFileName);
				idea.setDocumentPath(dest.getAbsolutePath());
			}

			ideaService.saveIdea(idea);

			return ResponseEntity.ok(Map.of("message", "Idea updated successfully"));
		} catch (IOException e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to upload document.");
		}
	}

}
