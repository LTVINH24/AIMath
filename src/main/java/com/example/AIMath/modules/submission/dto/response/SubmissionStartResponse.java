package com.example.AIMath.modules.submission.dto.response;

import com.example.AIMath.modules.assignmentquestion.dto.response.AssignmentQuestionResponse;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SubmissionStartResponse {
    Long id;
    Long assignmentId;
}
