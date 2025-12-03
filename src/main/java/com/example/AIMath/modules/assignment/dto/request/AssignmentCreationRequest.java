package com.example.AIMath.modules.assignment.dto.request;

import com.example.AIMath.modules.assignment.enums.AssignmentType;
import com.example.AIMath.modules.assignmentquestion.dto.request.AssignmentQuestionCreationRequest;
import com.example.AIMath.modules.questionanswer.dto.request.AnswerCreationRequest;
import com.example.AIMath.modules.questionfillblank.dto.request.FillBlankAnswerCreationRequest;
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
public class AssignmentCreationRequest {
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
