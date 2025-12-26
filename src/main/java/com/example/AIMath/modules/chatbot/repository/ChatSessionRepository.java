package com.example.AIMath.modules.chatbot.repository;

import com.example.AIMath.modules.chatbot.entity.ChatSession;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ChatSessionRepository extends JpaRepository<ChatSession, Long> {
    Page<ChatSession> findByUserIdOrderByCreatedAtDesc(UUID userId, Pageable pageable);
    Optional<ChatSession> findByIdAndUserId(Long id, UUID userId);
}
