package com.example.AIMath.modules.chatbot.service;

import com.example.AIMath.modules.chatbot.dto.request.ChatRequest;
import com.example.AIMath.modules.chatbot.dto.response.ChatResponse;
import com.example.AIMath.modules.chatbot.entity.ChatMessage;
import com.example.AIMath.modules.chatbot.entity.ChatSession;
import com.example.AIMath.modules.chatbot.enums.MessageSender;
import com.example.AIMath.modules.chatbot.mapper.ChatbotMapper;
import com.example.AIMath.modules.chatbot.repository.ChatMessageRepository;
import com.example.AIMath.modules.chatbot.repository.ChatSessionRepository;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import com.example.AIMath.shared.helper.HelperGetUser;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatBotService {
    final HelperGetUser helperGetUser;
    final ChatSessionRepository chatSessionRepository;
    final ChatMessageRepository chatMessageRepository;
    final ChatbotMapper chatbotMapper;

    @Transactional
    public ChatResponse processChat(ChatRequest request) {
        ChatSession chatSession = findAndSaveChatSession(request);
        ChatMessage chatMessage = ChatMessage.builder()
                .chatSession(chatSession)
                .message(request.getMessage())
                .imageUrl(request.getImageUrl())
                .sender(MessageSender.USER)
                .build();
        chatMessageRepository.save(chatMessage);
    }



    private



    private ChatSession findAndSaveChatSession(ChatRequest chatRequest)
    {
        ChatSession chatSession;
        UUID userId = helperGetUser.getCurrentUserId();
        if(chatRequest.getSessionId() == null)
        {
            chatSession = ChatSession.builder()
                    .title(chatRequest.getMessage().length() > 50 ? chatRequest.getMessage().substring(0, 47) + "..."
                            : chatRequest.getMessage())
                    .userId(userId)
                    .build();
            chatSession=chatSessionRepository.save(chatSession);
        }
        else
        {
            chatSession = chatSessionRepository.findById(chatRequest.getSessionId())
                    .orElseThrow(()-> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
            if(!chatSession.getUserId().equals(userId))
            {
                throw new AppException(ErrorCode.ACCESS_DENIED);
            }
        }
        return chatSession;
    }
}
