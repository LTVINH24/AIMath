package com.example.AIMath.modules.submissiondetail.mapper;

import com.example.AIMath.modules.assignmentquestion.mapper.AssignmentQuestionMapper;
import com.example.AIMath.modules.submissiondetail.dto.request.SubmissionDetailRequest;
import com.example.AIMath.modules.submissiondetail.dto.response.SubmissionDetailResponse;
import com.example.AIMath.modules.submissiondetail.entity.SubmissionDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SubmissionDetailMapper {
    @Mapping(target = "submission", ignore = true)
    @Mapping(target = "question", ignore = true)
    SubmissionDetail toSubmissionDetailEntity(SubmissionDetailRequest request);
    SubmissionDetailResponse toSubmissionDetailResponse(SubmissionDetail submissionDetail);
}
