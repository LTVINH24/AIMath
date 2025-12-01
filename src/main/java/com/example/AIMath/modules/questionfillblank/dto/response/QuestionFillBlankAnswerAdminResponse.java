package com.example.AIMath.modules.questionfillblank.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuestionFillBlankAnswerAdminResponse {
    Long id;
    Long questionId;
    Integer blankIndex;
    String answerText;
}
