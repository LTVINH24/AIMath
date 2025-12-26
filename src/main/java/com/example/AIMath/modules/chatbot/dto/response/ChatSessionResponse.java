package com.example.AIMath.modules.chatbot.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatSessionResponse {
    Long id;
    String title;
    Instant createdAt;
}
