package com.amdocs.IdeaVault.repository;

import com.amdocs.IdeaVault.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {
}
