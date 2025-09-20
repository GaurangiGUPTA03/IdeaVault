package com.amdocs.IdeaVault.repository;

import com.amdocs.IdeaVault.model.Investor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvestorRepository extends JpaRepository<Investor, Long> {
	boolean existsByEmail(String email);

	Investor findByEmail(String email);
}
