package com.example.AIMath.modules.assignmentquestion.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AssignmentQuestionService {
//    AssignmentQuestionRepository assignmentQuestionRepository;
//    AssignmentQuestionMapper assignmentQuestionMapper;
//    QuestionAnswerMapper questionAnswerMapper;
//    QuestionFillBlankAnswerMapper questionFillBlankAnswerMapper;
//    LessonRepository lessonRepository;
//    LessonService lessonService;
//    @Transactional
//    public AssignmentAdminResponse createQuestion(AssignmentCreationRequest request){
//        Assignment assignment = assignmentQuestionMapper.toQuestionEntity(request);
//        Lesson lesson = lessonService.getLessonOrThrow (request.getLessonId());
//        assignment.setLesson(lesson);
//        if(request.getQuestionAnswers() != null){
//           request.getQuestionAnswers().forEach(answerRequest -> {
//               QuestionAnswer questionAnswer = questionAnswerMapper.toQuestionAnswerEntity(answerRequest);
//               assignment.addQuestionAnswer(questionAnswer);
//           });
//        }
//        if(request.getQuestionFillBlankAnswers() != null){
//            request.getQuestionFillBlankAnswers().forEach(fillAnswerRequest -> {
//                QuestionFillBlankAnswer questionAnswer = questionFillBlankAnswerMapper.toQuestionFillBlankAnswerEntity(fillAnswerRequest);
//                assignment.addQuestionFillBlankAnswer(questionAnswer);
//            });
//        }
//        return assignmentQuestionMapper.toQuestionAdminResponse(assignmentQuestionRepository.save(assignment));
//    }
////
//    @Transactional
//    public AssignmentAdminResponse updateQuestion(AssignmentUpdateRequest request){
//        Assignment assignment = getQuestionOrThrow(request.getId());
//        assignmentQuestionMapper.updateQuestion(assignment, request);
//        Lesson lesson = lessonService.getLessonOrThrow(request.getLessonId());
//        assignment.setLesson(lesson);
//        assignment.setUpdatedAt(Instant.now());
//        if(request.getQuestionAnswers() != null){
//            updateQuestionAnswers(assignment, request.getQuestionAnswers());
//        }
//        if(request.getQuestionFillBlankAnswers() != null){
//            updateQuestionFillBlankAnswers(assignment, request.getQuestionFillBlankAnswers());
//        }
//        return assignmentQuestionMapper.toQuestionAdminResponse(assignmentQuestionRepository.save(assignment));
//    }
//
//    @Transactional
//    public void deleteQuestion(Long id){
//        Assignment assignment = getQuestionOrThrow(id);
//        assignmentQuestionRepository.delete(assignment);
//    }
//    private void updateQuestionAnswers(Assignment assignment, List<AnswerUpdateRequest> request)
//    {
//        Set<Long> requestAnswerIds = request.stream()
//                .map(AnswerUpdateRequest::getId)
//                .filter(Objects::nonNull)
//                .collect(Collectors.toSet());
//        // Remove answers not in the request
//        Iterator<QuestionAnswer> iterator = assignment.getQuestionAnswers().iterator();
//        while (iterator.hasNext()) {
//            QuestionAnswer answer = iterator.next();
//            if (!requestAnswerIds.contains(answer.getId())) {
//                answer.setQuestion(null);
//                iterator.remove();
//            }
//        }
//        // Update existing answers and add new ones
//        request.forEach(answerRequest -> {
//            if(answerRequest.getId() == null)
//            {
//               QuestionAnswer questionAnswer = questionAnswerMapper.toQuestionAnswerEntity(answerRequest);
//               assignment.addQuestionAnswer(questionAnswer);
//            }
//            else{
//               assignment.getQuestionAnswers().stream()
//                       .filter(answer ->answer.getId().equals(answerRequest.getId()))
//                       .findFirst()
//                       .ifPresent(answer -> {
//                            questionAnswerMapper.updateQuestionAnswer(answer, answerRequest);
//                       });
//            }
//        });
//    }
//
//    private void updateQuestionFillBlankAnswers(Assignment assignment, List<FillBlankAnswerUpdateRequest> request)
//    {
//        Set<Long> requestAnswerIds = request.stream()
//                .map(FillBlankAnswerUpdateRequest::getId)
//                .filter(Objects::nonNull)
//                .collect(Collectors.toSet());
//        // Remove answers not in the request
//        Iterator<QuestionFillBlankAnswer> iterator = assignment.getQuestionFillBlankAnswers().iterator();
//        while (iterator.hasNext()) {
//            QuestionFillBlankAnswer answer = iterator.next();
//            if (!requestAnswerIds.contains(answer.getId())) {
//                answer.setQuestion(null);
//                iterator.remove();
//            }
//        }
//        // Update existing answers and add new ones
//        request.forEach(answerRequest -> {
//            if(answerRequest.getId() == null)
//            {
//                QuestionFillBlankAnswer questionFillBlankAnswer = questionFillBlankAnswerMapper.toQuestionFillBlankAnswerEntity(answerRequest);
//                assignment.addQuestionFillBlankAnswer(questionFillBlankAnswer);
//            }
//            else{
//                assignment.getQuestionFillBlankAnswers().stream()
//                        .filter(answer ->answer.getId().equals(answerRequest.getId()))
//                        .findFirst()
//                        .ifPresent(answer -> {
//                            questionFillBlankAnswerMapper.updateQuestionFillBlankAnswer(answer, answerRequest);
//                        });
//            }
//        });
//    }
//
//
//
//    private Assignment getQuestionOrThrow(Long id){
//        return assignmentQuestionRepository.findById(id)
//                .orElseThrow(()->new AppException(ErrorCode.RESOURCE_NOT_FOUND));
//    }
}
