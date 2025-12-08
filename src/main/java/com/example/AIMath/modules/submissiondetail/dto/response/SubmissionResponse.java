package com.example.AIMath.modules.submissiondetail.dto.response;

import com.example.AIMath.modules.assignmentquestion.dto.response.AssignmentQuestionResponse;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class SubmissionResponse {
    Long id;
    String name;
    String description;
    String assignmentType;
    Integer durationMinutes;
    Long lessonId;
    Long chapterId;
    Long gradeId;
    List<AssignmentQuestionResponse> assignmentQuestions;
}
