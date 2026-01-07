package com.example.AIMath.modules.questionanswer.dto.response;

import com.example.AIMath.modules.questionanswer.enums.MatchingColumn;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuestionAnswerResultResponse {
    Long id;
    String content;
    String contentUrl;
    Boolean isCorrect;
    String matchKey;
    MatchingColumn matchingColumn;
    Integer displayOrder;
}
