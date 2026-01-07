package com.example.AIMath.modules.chatbot.dto.response;

import com.example.AIMath.modules.chatbot.enums.MessageSender;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatMessageResponse {
    Long id;
    String message;
    MessageSender sender;
    String imageUrl;
    Instant createdAt;
}
