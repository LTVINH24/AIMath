package com.example.AIMath.modules.chatbot.mapper;

import com.example.AIMath.modules.chatbot.dto.request.ChatRequest;
import com.example.AIMath.modules.chatbot.entity.ChatMessage;
import com.example.AIMath.modules.chatbot.entity.ChatSession;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ChatbotMapper {
    ChatMessage toChatMessage(ChatRequest request);
}
