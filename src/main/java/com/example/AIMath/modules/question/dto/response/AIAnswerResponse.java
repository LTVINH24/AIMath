package com.example.AIMath.modules.question.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AIAnswerResponse {
    @JsonProperty("content")
    String content;
    @JsonProperty("isCorrect")
    Boolean isCorrect;
    @JsonProperty("matchKey")
    String matchKey;
}
