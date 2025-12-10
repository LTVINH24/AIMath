package com.example.AIMath.modules.submission.mapper;

import com.example.AIMath.modules.assignmentquestion.entity.AssignmentQuestion;
import com.example.AIMath.modules.question.dto.response.QuestionIncludeAnswerResponse;
import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.question.mapper.QuestionMapper;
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

import java.util.*;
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

    @Mapping(source = "submission", target = "submissionDetails", qualifiedByName ="groupDetailsByQuestion" )
    SubmissionResponse toSubmissionResponse(Submission submission);


    SubmissionDetailResponse mapDetailToDto(SubmissionDetail detail);

    QuestionIncludeAnswerResponse toQuestionIncludeAnswerResponse(Question question);
    @Named("groupDetailsByQuestion")
    default List<QuestionResultResponse> groupDetailsByQuestion (Submission submission){
        if(submission.getSubmissionDetails() == null){
            return Collections.emptyList();
        }
        Map<Long,List<SubmissionDetail>> detailsSubmsissedByQuestionId = submission.getSubmissionDetails()
                .stream().collect(Collectors.groupingBy(detail -> detail.getQuestion().getId()));

        return submission.getAssignment().getAssignmentQuestions().stream()
                .sorted(Comparator.comparing(AssignmentQuestion::getDisplayOrder))
                .map(aq->{
                    Question question = aq.getQuestion();

                    List<SubmissionDetail> submissionDetails = detailsSubmsissedByQuestionId.getOrDefault(question.getId(), Collections.emptyList());

                    QuestionIncludeAnswerResponse questionDto = toQuestionIncludeAnswerResponse(question);

                    boolean isQuestionCorrect = !submissionDetails.isEmpty()&&
                            submissionDetails.stream().allMatch(detail -> Boolean.TRUE.equals(detail.getIsCorrect()));
                    List<SubmissionDetailResponse> submissionDetailResponses = submissionDetails.stream()
                            .map(this::mapDetailToDto)
                            .toList();
                    return QuestionResultResponse.builder()
                            .question(questionDto)
                            .isCorrect(isQuestionCorrect)
                            .userAnswersDetails(submissionDetailResponses)
                            .pointInQuestion(aq.getPoints())
                            .build();
                }).toList();
    }
}
