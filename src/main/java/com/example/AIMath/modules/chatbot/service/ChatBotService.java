package com.example.AIMath.modules.chatbot.service;

import com.example.AIMath.modules.chatbot.dto.request.ChatRequest;
import com.example.AIMath.modules.chatbot.dto.request.SwitchModelRequest;
import com.example.AIMath.modules.chatbot.dto.response.*;
import com.example.AIMath.modules.chatbot.entity.ChatMessage;
import com.example.AIMath.modules.chatbot.entity.ChatSession;
import com.example.AIMath.modules.chatbot.enums.MessageSender;
import com.example.AIMath.modules.chatbot.mapper.ChatbotMapper;
import com.example.AIMath.modules.chatbot.repository.ChatMessageRepository;
import com.example.AIMath.modules.chatbot.repository.ChatSessionRepository;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import com.example.AIMath.shared.helper.HelperGetUser;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.util.*;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatBotService {
    final HelperGetUser helperGetUser;
    final ChatSessionRepository chatSessionRepository;
    final ChatMessageRepository chatMessageRepository;
    final WebClient aiWebClient;
    final ChatbotMapper chatbotMapper;
    final  ObjectMapper objectMapper;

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

        AIChatResponse aiResponse = callChatbotAPI(request);

        ChatMessage botMessage = ChatMessage.builder()
                .chatSession(chatSession)
                .message(aiResponse.getAnswer())
                .modelName(aiResponse.getModelName())
                .sender(MessageSender.AI_ASSISTANT)
                .build();
        chatMessageRepository.save(botMessage);

        return ChatResponse.builder()
                .sessionId(chatSession.getId())
                .message(botMessage.getMessage())
                .modelName(botMessage.getModelName())
                .build();
    }

    public SwitchModelResponse switchModel(SwitchModelRequest request) {
        try
        {
            return aiWebClient.post()
                    .uri("/switch-model")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(BodyInserters.fromFormData("model_name",request.getModelName().getApiName()))
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, _ ->
                            Mono.error(new AppException(ErrorCode.EXTERNAL_API_ERROR)))
                    .bodyToMono(SwitchModelResponse.class)
                    .block();
        }
        catch (Exception e)
        {
            throw new AppException(ErrorCode.EXTERNAL_API_ERROR);
        }
    }

    public Page<ChatSessionResponse> getUserChatSessions(int page,int size)
    {
        UUID userId = helperGetUser.getCurrentUserId();
        Pageable pageable = PageRequest.of(page, size);
        return chatSessionRepository.findByUserIdOrderByCreatedAtDesc(userId,pageable)
                .map(chatbotMapper::toChatSessionResponse);
    }

    public ChatSessionDetailResponse getChatSessionDetail(Long sessionId)
    {
        UUID userId = helperGetUser.getCurrentUserId();
        ChatSession chatSession = chatSessionRepository.findByIdAndUserId(sessionId,userId)
                .orElseThrow(()-> new AppException(ErrorCode.ACCESS_DENIED));
        List<ChatMessage> messages = chatMessageRepository.findByChatSessionIdOrderByCreatedAtAsc(sessionId);
        List<ChatMessageResponse> messageResponses = chatbotMapper.toListChatMessageResponse(messages);
        return ChatSessionDetailResponse.builder()
                .id(sessionId)
                .title(chatSession.getTitle())
                .messages(messageResponses)
                .build();
    }

    private AIChatResponse callChatbotAPI(ChatRequest request) {
        MultipartBodyBuilder builder = getMultipartBodyBuilder(request);
        List<Map<String, String>> history = new ArrayList<>();
        if (request.getSessionId() != null) {
            List<ChatMessage> historyMessages = chatMessageRepository
                    .findTop6ByChatSessionIdOrderByCreatedAtDesc(request.getSessionId());

            history = historyMessages.stream()
                    .sorted(Comparator.comparing(ChatMessage::getCreatedAt))
                    .map(msg -> Map.of(
                            "role", msg.getSender().name(),
                            "content", msg.getMessage()
                    ))
                    .toList();
        }
        try{
            String historyJson = objectMapper.writeValueAsString(history);
            builder.part("history", historyJson);
        } catch (Exception e) {
            throw new AppException(ErrorCode.EXTERNAL_API_ERROR);
        }
        try{
            return aiWebClient.post()
                    .uri("/chat")
                    .contentType(MediaType.MULTIPART_FORM_DATA)
                    .body(BodyInserters.fromMultipartData(builder.build()))
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, _ ->
                            Mono.error(new AppException(ErrorCode.EXTERNAL_API_ERROR)))
                    .bodyToMono(AIChatResponse.class)
                    .block();
        } catch (Exception e) {
            throw new AppException(ErrorCode.EXTERNAL_API_ERROR);
        }
    }

    private  MultipartBodyBuilder getMultipartBodyBuilder(ChatRequest request) {
        String modelName = request.getModelName().getApiName();
        String modelToSend = (modelName != null && !modelName.isBlank())
                ? modelName
                : "gemini-2.5-flash";
        MultipartBodyBuilder builder = new MultipartBodyBuilder();
        builder.part("query", request.getMessage());
        builder.part("model_name", modelToSend);
        if(request.getImageUrl()!=null&& !request.getImageUrl().isBlank()){
               builder.part("image_url", request.getImageUrl());
        }
        if (request.getImageFile() != null && !request.getImageFile().isEmpty()) {
            try {
                ByteArrayResource fileResource = new ByteArrayResource(request.getImageFile().getBytes()) {
                    @Override
                    public String getFilename() {
                        return request.getImageFile().getOriginalFilename();
                    }
                };
                builder.part("image", fileResource);
            } catch (IOException e) {
                throw new AppException(ErrorCode.FILE_PROCESSING_ERROR);
            }
        }
        return builder;
    }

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
