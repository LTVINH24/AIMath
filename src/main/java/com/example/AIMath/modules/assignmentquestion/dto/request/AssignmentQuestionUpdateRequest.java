package com.example.AIMath.modules.assignmentquestion.dto.request;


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
    Long questionId;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Double points;
    @NotNull (message = "FIELD_CANNOT_BE_EMPTY")
    Integer displayOrder;
}
