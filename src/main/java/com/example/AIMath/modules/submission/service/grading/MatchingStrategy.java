package com.example.AIMath.modules.submission.service.grading;

import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import com.example.AIMath.modules.submission.dto.GradingResult;
import com.example.AIMath.modules.submission.entity.Submission;
import com.example.AIMath.modules.submissiondetail.dto.MatchingSubmission;
import com.example.AIMath.modules.submissiondetail.dto.request.SubmissionDetailRequest;
import com.example.AIMath.modules.submissiondetail.entity.SubmissionDetail;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class MatchingStrategy implements GradingStrategy {
    @Override
    public String getQuestionType() {
        return "MATCHING";
    }

    @Override
    public GradingResult grade(Question question, SubmissionDetailRequest userAnswerRequest, Double points, Submission submission) {
        // Get all answers from the question in the database
        List<QuestionAnswer> dbAnswers = question.getQuestionAnswers();
        // Map answer ID to QuestionAnswer for easy lookup
        Map<Long, QuestionAnswer> dbAnswerMap = dbAnswers.stream()
                .collect(Collectors.toMap(QuestionAnswer::getId, Function.identity()));
        // Count total unique pairs based on match keys
        long totalPairs = dbAnswers.stream()
                .map(QuestionAnswer::getMatchKey)
                .filter(Objects::nonNull)
                .distinct()
                .count();


        int correctCount = 0;
        List<SubmissionDetail> details = new ArrayList<>();
        Set<Long> processedLeftIds = new HashSet<>();

        List<MatchingSubmission> userMatching = userAnswerRequest.getMatching();
        if (userMatching !=null)
        {
            for (MatchingSubmission req : userMatching) {
                Long selectedId = req.getSelectedAnswerId();
                Long matchingId = req.getMatchingAnswerId();
                if (selectedId == null || matchingId == null || processedLeftIds.contains(selectedId)) {
                    continue;
                }

                processedLeftIds.add(selectedId);
                QuestionAnswer left = dbAnswerMap.get(selectedId);
                QuestionAnswer right = dbAnswerMap.get(matchingId);
                boolean isPairCorrect = false;
                if (left != null && right != null && left.getMatchKey() != null) {
                    if (left.getMatchKey().equals(right.getMatchKey())) {
                        isPairCorrect = true;
                        correctCount++;
                    }
                }

                details.add(SubmissionDetail.builder()
                        .submission(submission)
                        .question(question)
                        .selectedAnswerId(selectedId)
                        .matchingAnswerId(matchingId)
                        .isCorrect(isPairCorrect)
                        .pointsEarned(0.0)
                        .build());
            }
        }
        double earnedPoints = (correctCount == totalPairs) ? points : 0.0;
        return GradingResult.builder().score(earnedPoints).details(details).build();
    }
}
