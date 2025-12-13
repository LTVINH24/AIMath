package com.example.AIMath.modules.submissiondetail.dto.request;

import com.example.AIMath.modules.submissiondetail.dto.FillBlankSubmission;
import com.example.AIMath.modules.submissiondetail.dto.MatchingSubmission;
import com.example.AIMath.modules.submissiondetail.dto.MultipleChoiceSubmission;
import com.example.AIMath.modules.submissiondetail.dto.SingleChoiceSubmission;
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
    SingleChoiceSubmission singleChoice;
    Set<MultipleChoiceSubmission> multipleChoice;
    List<MatchingSubmission> matching;
    List<FillBlankSubmission> fillBlank;
}
