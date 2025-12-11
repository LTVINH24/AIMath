package com.example.AIMath.modules.notification.repository;

import com.example.AIMath.modules.notification.entity.Notification;

import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    Page<Notification> findByUserIdOrderByCreatedAtDesc(UUID userId, Pageable pageable);
    long countByUserIdAndIsReadFalse(UUID userId);
    Optional<Notification> findByIdAndUserId(Long id, UUID userId);
}
