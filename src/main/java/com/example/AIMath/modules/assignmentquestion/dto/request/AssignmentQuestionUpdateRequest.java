package com.example.AIMath.modules.assignmentquestion.dto.request;

import com.example.AIMath.modules.assignmentquestion.enums.AssignmentType;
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
public class AssignmentQuestionUpdateRequest {
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long id;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long lessonId;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    AssignmentType assignmentType;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String content;
    String difficulty;
    String explanation;
    List<AnswerUpdateRequest> questionAnswers;
    List<FillBlankAnswerUpdateRequest>questionFillBlankAnswers;
}
