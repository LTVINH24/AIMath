package com.example.AIMath.modules.submissiondetail.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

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
    List<MultipleChoiceRequest> multipleChoice;
    List<MatchingRequest> matching;
    List<FillBlankRequest> fillBlank;
}
