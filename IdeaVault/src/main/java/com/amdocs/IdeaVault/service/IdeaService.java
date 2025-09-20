package com.amdocs.IdeaVault.service;

import com.amdocs.IdeaVault.model.Idea;
import com.amdocs.IdeaVault.repository.IdeaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import com.amdocs.IdeaVault.model.User;

@Service
public class IdeaService {

	@Autowired
	private IdeaRepository ideaRepository;

	// Get list of all ideas
	public List<Idea> getAllIdeas() {
		return ideaRepository.findAll();
	}

	public List<Idea> getIdeasByCreator(User creator) {
		return ideaRepository.findByCreator(creator);
	}

	// Get idea details by ID
	public Optional<Idea> getIdeaById(Long id) {
		return ideaRepository.findById(id);

	}
	
	public boolean deleteIdeaById(Long id) {
        if (ideaRepository.existsById(id)) {
            ideaRepository.deleteById(id);
            return true;
        }
        return false;
    }
	
	public void saveIdea(Idea idea) {
	    ideaRepository.save(idea);
	}
}
