package com.example.AIMath.modules.assignmentquestion.dto.response;

import com.example.AIMath.modules.questionanswer.dto.response.QuestionAnswerAdminResponse;
import com.example.AIMath.modules.questionfillblank.dto.response.QuestionFillBlankAnswerAdminResponse;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class AssignmentQuestionResponse {
    Long id;
    Long questionId;
    Double points;
    Integer displayOrder;
}
