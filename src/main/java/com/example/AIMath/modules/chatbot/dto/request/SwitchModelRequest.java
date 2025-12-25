package com.example.AIMath.modules.chatbot.dto.request;


import com.example.AIMath.modules.chatbot.enums.ModelName;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SwitchModelRequest {
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    ModelName modelName;
}
