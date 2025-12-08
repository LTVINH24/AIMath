package com.example.AIMath.modules.submission.dto.request;

import com.example.AIMath.modules.submissiondetail.dto.request.SubmissionDetailRequest;
import com.example.AIMath.modules.submissiondetail.entity.SubmissionDetail;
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
public class SubmissionRequest {
    @NotNull (message = "FIELD_CANNOT_BE_EMPTY")
    Long id;
    List<SubmissionDetailRequest> submissionDetails;
}
