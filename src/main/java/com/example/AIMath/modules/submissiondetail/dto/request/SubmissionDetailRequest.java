package com.example.AIMath.modules.submissiondetail.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;
import java.util.Set;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SubmissionDetailRequest {
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long questionId;
    SingleChoiceRequest singleChoice;
    Set<MultipleChoiceRequest> multipleChoice;
    List<MatchingRequest> matching;
    List<FillBlankRequest> fillBlank;
}
