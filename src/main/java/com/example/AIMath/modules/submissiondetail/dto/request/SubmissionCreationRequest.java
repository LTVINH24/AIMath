package com.example.AIMath.modules.submissiondetail.dto.request;

import com.example.AIMath.modules.assignmentquestion.dto.request.AssignmentQuestionCreationRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SubmissionCreationRequest {
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String name;
    String description;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    AssignmentType assignmentType;
    Integer durationMinutes;
    Long lessonId;
    Long chapterId;
    Long gradeId;
    List<AssignmentQuestionCreationRequest> assignmentQuestions;
}
