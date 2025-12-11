package com.example.AIMath.modules.questionanswer.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuestionAnswerAdminResponse {
    Long id;
    Long questionId;
    String content;
    String contentUrl;
    Boolean isCorrect;
    String matchKey;
    Integer displayOrder;
}
