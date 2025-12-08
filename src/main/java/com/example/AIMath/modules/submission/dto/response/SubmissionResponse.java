package com.example.AIMath.modules.submission.dto.response;

import com.example.AIMath.modules.submissiondetail.dto.response.SubmissionDetailResponse;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class SubmissionResponse {
    Long id;
    Long assignmentId;
    Double score;
    List<SubmissionDetailResponse> submissionDetails;
    Instant startedAt;
    Instant submittedAt;
}
