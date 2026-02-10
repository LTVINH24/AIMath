package com.example.AIMath.modules.question.dto.response;

import com.example.AIMath.modules.question.enums.QuestionScope;
import com.example.AIMath.modules.questionanswer.dto.response.QuestionAnswerAdminResponse;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import com.example.AIMath.modules.questionfillblank.dto.response.QuestionFillBlankAnswerAdminResponse;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class QuestionAdminResponse {
    Long id;
    String lessonId;
    String questionType;
    String content;
    String contentUrl;
    String difficulty;
    String explanation;
    QuestionScope scope;
    List<QuestionAnswerAdminResponse> questionAnswers;
    List<QuestionFillBlankAnswerAdminResponse> questionFillBlankAnswers;
}
