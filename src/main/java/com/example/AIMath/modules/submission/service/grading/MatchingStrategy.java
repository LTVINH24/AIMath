package com.example.AIMath.modules.submission.service.grading;

import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import com.example.AIMath.modules.submission.dto.GradingResult;
import com.example.AIMath.modules.submission.entity.Submission;
import com.example.AIMath.modules.submissiondetail.dto.request.SubmissionDetailRequest;
import com.example.AIMath.modules.submissiondetail.entity.SubmissionDetail;

import java.util.ArrayList;
import java.util.List;

public class MatchingStrategy implements GradingStrategy {
    @Override
    public String getQuestionType() {
        return "MATCHING";
    }

    @Override
    public GradingResult grade(Question question, List<SubmissionDetailRequest> userAnswers, Double points, Submission submission) {
        List<QuestionAnswer> dbAnswers = question.getQuestionAnswers();
        long totalPairs = dbAnswers.stream().filter(a -> Boolean.TRUE.equals(a.getIsCorrect())).count();
        double pointPerPair = (totalPairs > 0) ? (points / totalPairs) : 0;
        double totalEarned = 0.0;
        List<SubmissionDetail> details = new ArrayList<>();

        for (SubmissionDetailRequest req : userAnswers) {
            QuestionAnswer left = findAnswer(dbAnswers, req.getSelectedAnswerId());
            QuestionAnswer right = findAnswer(dbAnswers, req.getMatchingAnswerId());

            boolean isPairCorrect = false;
            if (left != null && right != null && left.getMatchKey() != null) {
                if (left.getMatchKey().equals(right.getMatchKey())) {
                    isPairCorrect = true;
                }
            }

            double p = isPairCorrect ? pointPerPair : 0.0;
            totalEarned += p;

            details.add(SubmissionDetail.builder()
                    .submission(submission)
                    .question(question)
                    .selectedAnswerId(req.getSelectedAnswerId())
                    .matchingAnswerId(req.getMatchingAnswerId())
                    .isCorrect(isPairCorrect)
                    .pointsEarned(p)
                    .build());
        }
        return GradingResult.builder().score(totalEarned).details(details).build();

    }
    private QuestionAnswer findAnswer(List<QuestionAnswer> questionAnswers, Long id){
        if(id==null){
            return null;
        }
        return questionAnswers.stream()
                .filter(a->a.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
