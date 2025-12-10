package com.example.AIMath.modules.questionfillblank.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuestionFillBlankAnswerResultResponse {
    Long id;
    Integer blankIndex;
    String answerText;
}
