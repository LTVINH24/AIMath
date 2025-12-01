package com.example.AIMath.modules.question.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class FillBlankAnswerCreationDTO {
    @NotNull (message = "FIELD_CANNOT_BE_EMPTY")
    Integer blankIndex;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String answerText;
}
