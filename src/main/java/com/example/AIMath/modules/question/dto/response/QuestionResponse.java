package com.example.AIMath.modules.question.dto.response;

import com.example.AIMath.modules.questionanswer.dto.response.QuestionAnswerAdminResponse;
import com.example.AIMath.modules.questionanswer.dto.response.QuestionAnswerResponse;
import com.example.AIMath.modules.questionfillblank.dto.response.QuestionFillBlankAnswerAdminResponse;
import com.example.AIMath.modules.questionfillblank.dto.response.QuestionFillBlankAnswerResponse;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class QuestionResponse {
    Long id;
    String lessonId;
    String questionType;
    String content;
    String difficulty;
    String explanation;
    List<QuestionAnswerResponse> questionAnswers;
    List<QuestionFillBlankAnswerResponse> questionFillBlankAnswers;
}
