package com.amdocs.IdeaVault.repository;

import com.amdocs.IdeaVault.model.Notification;
import com.amdocs.IdeaVault.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
	List<Notification> findByUserOrderByCreatedAtDesc(User user);
}
