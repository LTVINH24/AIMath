package com.example.AIMath.modules.chatbot.repository;

import com.example.AIMath.modules.chatbot.dto.response.ChatMessageResponse;
import com.example.AIMath.modules.chatbot.entity.ChatMessage;
import com.example.AIMath.modules.chatbot.entity.ChatSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    List<ChatMessage> findByChatSessionIdOrderByCreatedAtAsc(Long chatSessionId);
    List<ChatMessage> findTop6ByChatSessionIdOrderByCreatedAtDesc(Long chatSessionId);
}
