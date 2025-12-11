package com.example.AIMath.modules.question.dto.response;

import com.example.AIMath.modules.questionanswer.dto.response.QuestionAnswerResultResponse;
import com.example.AIMath.modules.questionfillblank.dto.response.QuestionFillBlankAnswerResultResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class QuestionIncludeAnswerResponse {
    Long id;
    String questionType;
    String content;
    String contentUrl;
    String difficulty;
    List<QuestionAnswerResultResponse> questionAnswers;
    List<QuestionFillBlankAnswerResultResponse> questionFillBlankAnswers;
}
