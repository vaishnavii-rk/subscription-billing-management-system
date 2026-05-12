package com.project.subscription.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.subscription.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Integer> {
}