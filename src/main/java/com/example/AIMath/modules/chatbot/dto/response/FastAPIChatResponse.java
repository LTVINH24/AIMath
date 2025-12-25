package com.example.AIMath.modules.chatbot.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.experimental.FieldDefaults;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class FastAPIChatResponse {
    private String answer;
    @JsonProperty("model_name")
    private String modelName;
}
