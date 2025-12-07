package com.example.AIMath.modules.assignment.dto.request;

import com.example.AIMath.modules.assignment.enums.AssignmentType;
import com.example.AIMath.modules.assignmentquestion.dto.request.AssignmentQuestionCreationRequest;
import com.example.AIMath.modules.assignmentquestion.dto.request.AssignmentQuestionUpdateRequest;
import com.example.AIMath.modules.questionanswer.dto.request.AnswerUpdateRequest;
import com.example.AIMath.modules.questionfillblank.dto.request.FillBlankAnswerUpdateRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AssignmentUpdateRequest {
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long id;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String name;
    String description;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    AssignmentType assignmentType;
    Integer durationMinutes;
    Long lessonId;
    Long chapterId;
    Long gradeId;
    List<AssignmentQuestionUpdateRequest> assignmentQuestions;
}
