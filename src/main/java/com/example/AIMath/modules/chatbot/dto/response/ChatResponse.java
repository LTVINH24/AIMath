package com.example.AIMath.modules.chatbot.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatResponse {
    Long sessionId;
    String message;
    String modelName;
}
