package com.amdocs.IdeaVault.repository;

import com.amdocs.IdeaVault.model.Idea;
import com.amdocs.IdeaVault.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IdeaRepository extends JpaRepository<Idea, Long> {
	List<Idea> findByCreator(User creator);
}
