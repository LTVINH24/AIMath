package com.example.AIMath.modules.submission.dto.response;

import com.example.AIMath.modules.submissiondetail.dto.response.SubmissionDetailResponse;
import lombok.*;

import java.time.Instant;
import java.util.List;

@Setter
@Getter
@Builder
@NoArgsConstructor // Cần cho thư viện JSON
@AllArgsConstructor
public class SubmissionResponse {
    Long id;
    Double score;
    Instant startedAt;
    Instant submittedAt;
    List<QuestionResultResponse> submissionDetails;
}
