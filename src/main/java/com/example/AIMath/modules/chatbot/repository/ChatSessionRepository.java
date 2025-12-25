package com.example.AIMath.modules.chatbot.repository;

import com.example.AIMath.modules.chatbot.entity.ChatSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatSessionRepository extends JpaRepository<ChatSession, Long> {
}
