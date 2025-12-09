package com.example.AIMath.modules.submission.mapper;

import com.example.AIMath.modules.submission.dto.request.SubmissionStartRequest;
import com.example.AIMath.modules.submission.dto.response.SubmissionResponse;
import com.example.AIMath.modules.submission.dto.response.SubmissionStartResponse;
import com.example.AIMath.modules.submission.entity.Submission;
import com.example.AIMath.modules.submissiondetail.mapper.SubmissionDetailMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {
        SubmissionDetailMapper.class
})
public interface SubmissionMapper {
    @Mapping(target = "assignment", ignore = true)
    @Mapping(target = "submissionDetails", ignore = true)
    Submission toSubmissionEntity(SubmissionStartRequest request);

    @Mapping(source = "assignment.id", target = "assignmentId")
    SubmissionStartResponse toSubmissionStartResponse(Submission submission);

    @Mapping(source = "assignment.id", target = "assignmentId")
    SubmissionResponse toSubmissionResponse(Submission submission);
}
