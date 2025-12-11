package com.example.AIMath.modules.questionanswer.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuestionAnswerResponse {
    Long id;
    Long questionId;
    String content;
    String contentUrl;
    Integer displayOrder;
}
