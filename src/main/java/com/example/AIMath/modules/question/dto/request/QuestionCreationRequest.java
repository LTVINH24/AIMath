package com.example.AIMath.modules.question.dto.request;

import com.example.AIMath.modules.question.enums.QuestionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class QuestionCreationRequest {
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long lessonId;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    QuestionType questionType;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String content;
    String difficulty;
    String explanation;
}
