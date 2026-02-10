package com.example.AIMath.modules.exercisegeneration.service;


import com.example.AIMath.modules.aimodel.service.AIModelService;
import com.example.AIMath.modules.assignment.dto.response.AssignmentResponse;
import com.example.AIMath.modules.assignment.entity.Assignment;
import com.example.AIMath.modules.assignment.enums.AssignmentScope;
import com.example.AIMath.modules.assignment.enums.AssignmentType;
import com.example.AIMath.modules.assignment.mapper.AssignmentMapper;
import com.example.AIMath.modules.assignment.repository.AssignmentRepository;
import com.example.AIMath.modules.assignmentquestion.entity.AssignmentQuestion;
import com.example.AIMath.modules.chapter.entity.Chapter;
import com.example.AIMath.modules.chapter.service.ChapterService;
import com.example.AIMath.modules.exercisegeneration.dto.request.AIChapterRequest;
import com.example.AIMath.modules.exercisegeneration.dto.request.ExerciseGenerationRequest;
import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.lesson.service.LessonService;
import com.example.AIMath.modules.question.dto.response.AIQuestionResponse;
import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.question.enums.QuestionScope;
import com.example.AIMath.modules.question.enums.QuestionType;
import com.example.AIMath.modules.question.mapper.QuestionMapper;
import com.example.AIMath.modules.question.repository.QuestionRepository;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import com.example.AIMath.modules.questionanswer.mapper.QuestionAnswerMapper;
import com.example.AIMath.modules.questionfillblank.entity.QuestionFillBlankAnswer;
import com.example.AIMath.modules.questionfillblank.mapper.QuestionFillBlankAnswerMapper;
import com.example.AIMath.modules.token.service.TokenService;
import com.example.AIMath.modules.user.entity.User;
import com.example.AIMath.shared.enums.Feature;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import com.example.AIMath.shared.helper.HelperGetUser;
import com.example.AIMath.shared.helper.RandomUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class ExerciseGenerationService {

    HelperGetUser helperGetUser;
    ChapterService chapterService;
    LessonService lessonService;
    RandomUtils randomUtils;
    WebClient aiWebClient;
    QuestionMapper questionMapper;
    QuestionFillBlankAnswerMapper questionFillBlankAnswerMapper;
    QuestionAnswerMapper questionAnswerMapper;
    QuestionRepository questionRepository;
    AssignmentRepository assignmentRepository;
    AssignmentMapper assignmentMapper;
    AIModelService aiModelService;
    TokenService tokenService;
    @Transactional
    public AssignmentResponse generateExercise(ExerciseGenerationRequest request) {
        aiModelService.checkAIModelIsActive(request.getModelName().name());
        User user = helperGetUser.getCurrentUser();
        tokenService.checkSufficientTokensWithFeature(user.getId(), Feature.GENERATION,request.getModelName());
        String modelName = request.getModelName().getApiName();
        String modelToSend = (modelName != null && !modelName.isBlank())
                ? modelName
                : "llama-4-scout";

        List<AIChapterRequest> aiChapterRequests = getLessonsAndChapters(request);
        List<AIQuestionResponse> responses = aiWebClient.post()
                .uri(uriBuilder ->
                        uriBuilder.path("/generate_general_exercises")
                                .queryParam("model_name", modelToSend)
                                .build()
                        )
                .bodyValue(aiChapterRequests)
                .retrieve()
                .onStatus(HttpStatusCode::isError, _ ->
                        Mono.error(new AppException(ErrorCode.EXTERNAL_API_ERROR)))
                .bodyToMono(new ParameterizedTypeReference<List<AIQuestionResponse>>() {})
                .block();
        if (responses == null || responses.isEmpty()) {
            throw new AppException(ErrorCode.EXTERNAL_API_ERROR);
        }
        List<Question> savedQuestions = saveQuestions(responses, user);
        Assignment savedAssignment = saveAssignment(savedQuestions,user,request.getDurationMinutes());
        tokenService.processTokenTransactionForAIFeature(user.getId(),Feature.GENERATION,request.getModelName());
        return assignmentMapper.toAssignmentResponse(savedAssignment);

    }

    private Assignment saveAssignment(List<Question> questions, User user,Integer durationMinutes) {
        Assignment assignment = Assignment.builder()
                .name(user.getFullName()+"'s AI Generated Exercise")
                .description("Exercise generated by AI")
                .assignmentType(AssignmentType.AI_PRACTICE)
                .durationMinutes(durationMinutes)
                .scope(AssignmentScope.PRIVATE)
                .ownerId(user.getId())
                .build();

        Double pointsPerQuestion = questions.isEmpty() ? 0 : 10.0 / questions.size();
        int orderCounter = 1;
        for(Question question:questions){
            AssignmentQuestion assignmentQuestion = AssignmentQuestion.builder()
                    .question(question)
                    .points(pointsPerQuestion)
                    .displayOrder(orderCounter++)
                    .build();
            assignment.addAssignmentQuestion(assignmentQuestion);
        }
        return assignmentRepository.save(assignment);
    }

    private List<Question> saveQuestions( List<AIQuestionResponse> responses, User user)
    {
        List<Question> questionsToSave = new ArrayList<>();
        for (AIQuestionResponse response: responses )
        {
            Question question = questionMapper.toQuestionEntity(response);
            question.setOwnerId(user.getId());
            question.setQuestionType(response.getQuestionType().toUpperCase());
            question.setScope(QuestionScope.PRIVATE);
            if(Objects.equals(question.getQuestionType(), QuestionType.FILL_BLANK.name()))
            {
                List<QuestionFillBlankAnswer> answers = questionFillBlankAnswerMapper.toListQuestionFillBlankAnswerEntity(response.getFillAnswers());
                for (QuestionFillBlankAnswer answer : answers) {
                    question.addQuestionFillBlankAnswer(answer);
                }
            }
            else{
                List<QuestionAnswer> answers = questionAnswerMapper.toListQuestionAnswerEntity(response.getChoiceAnswers());
                for(int i =0;i<answers.size();i++)
                {
                    QuestionAnswer answer = answers.get(i);
                    answer.setDisplayOrder(i+1);
                    question.addQuestionAnswer(answer);
                }
            }
            questionsToSave.add(question);
        }
        return questionRepository.saveAll(questionsToSave);
    }
    private List<AIChapterRequest> getLessonsAndChapters(ExerciseGenerationRequest request) {
        List<String> requestedTypes = request.getExerciseTypes() != null
                ? request.getExerciseTypes()
                : List.of("single_choice");
        if (hasData(request.getLessonIds())) {
            return processByLessonIds(request.getLessonIds(), requestedTypes, request.getMessage());
        }

        if (hasData(request.getChapterIds())) {
            return processByChapterIds(request.getChapterIds(), requestedTypes,request.getMessage());
        }
        return processBySemester(request.getSemester(), requestedTypes,request.getMessage());
    }


    private List<AIChapterRequest> processByLessonIds(List<Long> lessonIds, List<String> exerciseTypes,String message) {
        List<Long> selectedIds = randomUtils.pickRandom(lessonIds, 3);
        List<Lesson> lessons = lessonService.getLessonsByIds(selectedIds);

        Map<Chapter, List<Lesson>> lessonsByChapter = lessons.stream()
                .collect(Collectors.groupingBy(Lesson::getChapter));

        return lessonsByChapter.entrySet().stream()
                .map(entry -> {
                    Chapter chapter = entry.getKey();
                    List<String> lessonNames = entry.getValue().stream()
                            .map(Lesson::getName)
                            .toList();
                    return buildAIChapterRequest(chapter, lessonNames, exerciseTypes,message);
                })
                .toList();
    }

    private List<AIChapterRequest> processByChapterIds(List<Long> chapterIds, List<String> exerciseTypes,String message) {
        List<Long> selectedIds = randomUtils.pickRandom(chapterIds, 3);
        List<Chapter> chapters = chapterService.getChaptersByIds(selectedIds);
        return mapChaptersToRequests(chapters, exerciseTypes,message);
    }

    private List<AIChapterRequest> processBySemester(String semester, List<String> exerciseTypes,String message) {
        if(semester == null || semester.isEmpty()) {
            semester = "1";
        }
        User user = helperGetUser.getCurrentUser();
        List<Chapter> allChapters = chapterService.getChaptersByGradeAndSemester(user.getGrade(), semester);
        List<Chapter> selectedChapters = randomUtils.pickRandom(allChapters, 3);
        return mapChaptersToRequests(selectedChapters, exerciseTypes,message);
    }

    private List<AIChapterRequest> mapChaptersToRequests(List<Chapter> chapters, List<String> exerciseTypes,String message) {
        return chapters.stream()
                .map(chapter -> {
                    List<Lesson> allLessons = lessonService.getAllLessonsByChapterId(chapter.getId());
                    List<Lesson> selectedLessons = randomUtils.pickRandom(allLessons, 1);

                    List<String> lessonNames = selectedLessons.stream()
                            .map(Lesson::getName)
                            .toList();
                    return buildAIChapterRequest(chapter, lessonNames, exerciseTypes,message);
                })
                .toList();
    }

    private AIChapterRequest buildAIChapterRequest(Chapter chapter, List<String> lessonNames, List<String> exerciseTypes, String message) {
        return AIChapterRequest.builder()
                .semester(chapter.getSemester())
                .chapterName(chapter.getName())
                .grade(chapter.getGrade().getName())
                .lessons(lessonNames)
                .exercise_types(exerciseTypes)
                .message(message)
                .build();
    }

    private boolean hasData(List<?> list) {
        return list != null && !list.isEmpty();
    }
}
