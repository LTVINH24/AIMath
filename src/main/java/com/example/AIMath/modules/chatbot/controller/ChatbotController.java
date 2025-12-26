package com.example.AIMath.modules.chatbot.controller;

import com.example.AIMath.modules.chatbot.dto.request.ChatRequest;
import com.example.AIMath.modules.chatbot.dto.request.SwitchModelRequest;
import com.example.AIMath.modules.chatbot.dto.response.ChatResponse;
import com.example.AIMath.modules.chatbot.dto.response.ChatSessionDetailResponse;
import com.example.AIMath.modules.chatbot.dto.response.ChatSessionResponse;
import com.example.AIMath.modules.chatbot.dto.response.SwitchModelResponse;
import com.example.AIMath.modules.chatbot.service.ChatBotService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chatbot")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class ChatbotController {
    ChatBotService chatBotService;
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<ChatResponse> chatWithBot(@Valid @ModelAttribute ChatRequest request)
    {
        return ApiResponse.<ChatResponse>builder()
                .result(chatBotService.processChat(request))
                .build();
    }
    @PostMapping("/switch-model")
    public ApiResponse<SwitchModelResponse> switchModel(SwitchModelRequest request) {
        return ApiResponse.<SwitchModelResponse>builder()
                .result(chatBotService.switchModel(request))
                .build();
    }
    @GetMapping("/sessions")
    public ApiResponse<Page<ChatSessionResponse>> getChatSessions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
       return ApiResponse.<Page<ChatSessionResponse>>builder()
                .result(chatBotService.getUserChatSessions(page, size))
                .build();
    }
    @GetMapping("/sessions/{id}")
    public ApiResponse<ChatSessionDetailResponse> getChatSessionDetails(
            @PathVariable Long id
    ) {
        return ApiResponse.<ChatSessionDetailResponse>builder()
                .result(chatBotService.getChatSessionDetail(id))
                .build();
    }
}
