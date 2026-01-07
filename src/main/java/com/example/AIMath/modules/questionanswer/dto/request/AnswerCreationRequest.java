package com.example.AIMath.modules.questionanswer.dto.request;

import com.example.AIMath.modules.questionanswer.enums.MatchingColumn;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AnswerCreationRequest {
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String content;
    Boolean isCorrect;
    String matchKey;
    MatchingColumn matchingColumn;
    Integer displayOrder;
}
