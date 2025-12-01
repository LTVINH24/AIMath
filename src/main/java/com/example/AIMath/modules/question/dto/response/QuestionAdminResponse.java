package com.example.AIMath.modules.question.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuestionAdminResponse {
    Long id;
    String lessonId;
    String questionType;
    String content;
    String difficulty;
    String explanation;
}
