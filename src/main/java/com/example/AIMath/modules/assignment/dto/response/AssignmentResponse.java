package com.example.AIMath.modules.assignment.dto.response;

import com.example.AIMath.modules.assignmentquestion.dto.response.AssignmentQuestionResponse;
import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.time.Instant;

@Data
@Builder
public class AssignmentResponse {
    Long id;
    String name;
    String description;
    String assignmentType;
    Integer durationMinutes;
    Long lessonId;
    Long chapterId;
    Long gradeId;
    List<AssignmentQuestionResponse> assignmentQuestions;
    Instant createdAt;
    Instant updatedAt;
}
