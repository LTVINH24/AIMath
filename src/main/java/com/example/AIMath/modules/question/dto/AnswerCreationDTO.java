package com.example.AIMath.modules.question.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AnswerCreationDTO {
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String content;
    Boolean isCorrect;
    String matchKey;
    Integer displayOrder;
}
