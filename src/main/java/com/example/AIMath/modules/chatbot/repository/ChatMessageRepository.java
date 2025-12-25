package com.example.AIMath.modules.chatbot.repository;

import com.example.AIMath.modules.chatbot.entity.ChatMessage;
import com.example.AIMath.modules.chatbot.entity.ChatSession;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
}
