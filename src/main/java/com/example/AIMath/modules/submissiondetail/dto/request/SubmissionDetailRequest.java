package com.example.AIMath.modules.submissiondetail.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SubmissionDetailRequest {
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long questionId;
    Long selectedAnswerId;
    Long matchingAnswerId;
    Integer blankIndex;
    String answerText;
}
