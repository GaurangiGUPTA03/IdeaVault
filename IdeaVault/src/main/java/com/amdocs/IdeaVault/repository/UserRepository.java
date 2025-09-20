package com.amdocs.IdeaVault.repository;

import com.amdocs.IdeaVault.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
	boolean existsByEmail(String email);

	// (for getting current user)Add this method for finding user by email
	User findByEmail(String email);
}
