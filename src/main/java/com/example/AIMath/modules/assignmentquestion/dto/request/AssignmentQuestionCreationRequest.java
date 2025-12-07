package com.example.AIMath.modules.assignmentquestion.dto.request;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AssignmentQuestionCreationRequest {
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long questionId;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Double points;
    @NotNull (message = "FIELD_CANNOT_BE_EMPTY")
    Integer displayOrder;
}
