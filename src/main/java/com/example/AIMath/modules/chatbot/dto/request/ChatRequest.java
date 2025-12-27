package com.example.AIMath.modules.chatbot.dto.request;


import com.example.AIMath.modules.chatbot.enums.ModelName;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.web.multipart.MultipartFile;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatRequest {
    Long sessionId;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String message;
    MultipartFile imageFile;
    String imageUrl;
    ModelName modelName;
}
