package com.example.AIMath.modules.assignmentquestion.dto.request;

import com.example.AIMath.modules.assignmentquestion.enums.AssignmentType;
import com.example.AIMath.modules.questionanswer.dto.request.AnswerCreationRequest;
import com.example.AIMath.modules.questionfillblank.dto.request.FillBlankAnswerCreationRequest;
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
public class AssignmentCreationRequest {
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long lessonId;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    AssignmentType assignmentType;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String content;
    String difficulty;
    String explanation;
    List<AnswerCreationRequest> questionAnswers;
    List<FillBlankAnswerCreationRequest>questionFillBlankAnswers;
}
