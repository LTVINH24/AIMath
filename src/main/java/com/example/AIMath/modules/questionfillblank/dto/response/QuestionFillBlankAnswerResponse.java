package com.example.AIMath.modules.questionfillblank.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuestionFillBlankAnswerResponse {
    Long id;
    Long questionId;
}
