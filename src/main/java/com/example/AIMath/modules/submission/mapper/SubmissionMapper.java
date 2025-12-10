package com.example.AIMath.modules.submission.mapper;

import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.submission.dto.request.SubmissionStartRequest;
import com.example.AIMath.modules.submission.dto.response.QuestionResultResponse;
import com.example.AIMath.modules.submission.dto.response.SubmissionResponse;
import com.example.AIMath.modules.submission.dto.response.SubmissionStartResponse;
import com.example.AIMath.modules.submission.entity.Submission;
import com.example.AIMath.modules.submissiondetail.dto.response.SubmissionDetailResponse;
import com.example.AIMath.modules.submissiondetail.entity.SubmissionDetail;
import com.example.AIMath.modules.submissiondetail.mapper.SubmissionDetailMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = {
        SubmissionDetailMapper.class
})
public interface SubmissionMapper {
    @Mapping(target = "assignment", ignore = true)
    @Mapping(target = "submissionDetails", ignore = true)
    Submission toSubmissionEntity(SubmissionStartRequest request);

    @Mapping(source = "assignment.id", target = "assignmentId")
    SubmissionStartResponse toSubmissionStartResponse(Submission submission);

    @Mapping(source = "submission", target = "questionResults", qualifiedByName ="groupDetailsByQuestion" )
    SubmissionResponse toSubmissionResponse(Submission submission);


    SubmissionDetailResponse mapDetailToDto(SubmissionDetail detail);
    @Named("groupDetailsByQuestion")
    default List<QuestionResultResponse> groupDetailsByQuestion (Submission submission){
        if(submission.getSubmissionDetails() == null){
            return Collections.emptyList();
        }

        Map<Question,List<SubmissionDetail>> groupedDetailsByQuestion = submission.getSubmissionDetails()
                .stream().collect(Collectors.groupingBy(SubmissionDetail::getQuestion));

        return groupedDetailsByQuestion.entrySet().stream().map(
                entry->{
                    Question question = entry.getKey();
                    List<SubmissionDetail> submissionDetails = entry.getValue();


                    boolean isQuestionCorrect = !submissionDetails.isEmpty() && submissionDetails.stream()
                            .allMatch(detail -> Boolean.TRUE.equals(detail.getIsCorrect()));

                    List<SubmissionDetailResponse> submissionDetailResponses = submissionDetails.stream()
                            .map(this::mapDetailToDto)
                            .toList();
                    return QuestionResultResponse.builder()
                            .questionId(question.getId())
                            .isCorrect(isQuestionCorrect)
                            .answerDetails(submissionDetailResponses)
                            .build();
                }
        ).toList();

    }
}
