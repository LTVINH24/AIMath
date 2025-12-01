package com.example.AIMath.modules.questionanswer.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuestionResponse {
    Long id;
    Long lessonId;
    String contentType;
    String contentUrl;
}
