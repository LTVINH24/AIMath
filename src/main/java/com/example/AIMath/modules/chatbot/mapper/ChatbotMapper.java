package com.example.AIMath.modules.chatbot.mapper;

import com.example.AIMath.modules.chatbot.dto.request.ChatRequest;
import com.example.AIMath.modules.chatbot.dto.response.ChatMessageResponse;
import com.example.AIMath.modules.chatbot.dto.response.ChatSessionResponse;
import com.example.AIMath.modules.chatbot.entity.ChatMessage;
import com.example.AIMath.modules.chatbot.entity.ChatSession;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ChatbotMapper {
    ChatMessage toChatMessage(ChatRequest request);
    ChatSessionResponse toChatSessionResponse(ChatSession chatSession);
    ChatMessageResponse toChatMessageResponse(ChatMessage chatMessage);
    List<ChatMessageResponse> toListChatMessageResponse(List<ChatMessage> chatMessages);
}
