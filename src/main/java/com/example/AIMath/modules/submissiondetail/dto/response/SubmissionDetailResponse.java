package com.example.AIMath.modules.submissiondetail.dto.response;

import com.example.AIMath.modules.assignmentquestion.dto.response.AssignmentQuestionResponse;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SubmissionDetailResponse {
    Long id;
    Long questionId;
    Long selectedAnswerId;
    Long matchingAnswerId;
    Integer blankIndex;
    String answerText;
    Double pointsEarned;
    Boolean isCorrect;
}
