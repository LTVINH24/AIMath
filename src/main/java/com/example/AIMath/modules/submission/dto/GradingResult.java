package com.example.AIMath.modules.submission.dto;

import com.example.AIMath.modules.submissiondetail.dto.response.SubmissionDetailResponse;
import com.example.AIMath.modules.submissiondetail.entity.SubmissionDetail;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Setter
@Getter
@Builder
@FieldDefaults(level = lombok.AccessLevel.PRIVATE)
public class GradingResult {
    Double score;
    List<SubmissionDetail> details;
}
