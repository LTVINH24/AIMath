package com.example.AIMath.modules.chatbot.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatSessionDetailResponse {
    Long id;
    String title;
    List<ChatMessageResponse> messages;
}
