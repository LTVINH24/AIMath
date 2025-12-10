package com.example.AIMath.modules.submissiondetail.dto.response;

import com.example.AIMath.modules.assignmentquestion.dto.response.AssignmentQuestionResponse;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubmissionDetailResponse {
    Long id;
    Long selectedAnswerId;
    Long matchingAnswerId;
    Integer blankIndex;
    String answerText;
    Boolean isCorrect;
}
