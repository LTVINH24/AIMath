package com.example.AIMath.modules.exercisegeneration.service;


import com.example.AIMath.modules.assignment.dto.response.AssignmentResponse;
import com.example.AIMath.modules.chapter.entity.Chapter;
import com.example.AIMath.modules.chapter.service.ChapterService;
import com.example.AIMath.modules.exercisegeneration.dto.request.AIChapterRequest;
import com.example.AIMath.modules.exercisegeneration.dto.request.ExerciseGenerationRequest;
import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.lesson.service.LessonService;
import com.example.AIMath.modules.question.dto.response.AIQuestionResponse;
import com.example.AIMath.modules.user.entity.User;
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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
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
    @Transactional
    public AssignmentResponse generateExercise(ExerciseGenerationRequest request) {
        List<AIChapterRequest> aiChapterRequests = getLessonsAndChapters(request);
        List<List<AIQuestionResponse>> responses = aiWebClient.post()
                .uri("/generate_general_exercises")
                .bodyValue(aiChapterRequests)
                .retrieve()
                .onStatus(HttpStatusCode::isError, _ ->
                        Mono.error(new AppException(ErrorCode.EXTERNAL_API_ERROR)))
                .bodyToMono(new ParameterizedTypeReference<List<AiQuestionDto>>() {})
                .block();
        if (responses == null || responses.isEmpty()) {
            throw new AppException(ErrorCode.EXTERNAL_API_ERROR);
        }





    }
    private List<AIChapterRequest> getLessonsAndChapters(ExerciseGenerationRequest request) {
        List<String> requestedTypes = request.getExerciseTypes() != null
                ? request.getExerciseTypes()
                : List.of("single_choice");
        if (hasData(request.getLessonIds())) {
            return processByLessonIds(request.getLessonIds(), requestedTypes);
        }

        if (hasData(request.getChapterIds())) {
            return processByChapterIds(request.getChapterIds(), requestedTypes);
        }
        return processBySemester(request.getSemester(), requestedTypes);
    }


    private List<AIChapterRequest> processByLessonIds(List<Long> lessonIds, List<String> exerciseTypes) {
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
                    return buildAIChapterRequest(chapter, lessonNames, exerciseTypes);
                })
                .toList();
    }

    private List<AIChapterRequest> processByChapterIds(List<Long> chapterIds, List<String> exerciseTypes) {
        List<Long> selectedIds = randomUtils.pickRandom(chapterIds, 3);
        List<Chapter> chapters = chapterService.getChaptersByIds(selectedIds);
        return mapChaptersToRequests(chapters, exerciseTypes);
    }

    private List<AIChapterRequest> processBySemester(String semester, List<String> exerciseTypes) {
        User user = helperGetUser.getCurrentUser();
        List<Chapter> allChapters = chapterService.getChaptersByGradeAndSemester(user.getGrade(), semester);
        List<Chapter> selectedChapters = randomUtils.pickRandom(allChapters, 3);
        return mapChaptersToRequests(selectedChapters, exerciseTypes);
    }

    private List<AIChapterRequest> mapChaptersToRequests(List<Chapter> chapters, List<String> exerciseTypes) {
        return chapters.stream()
                .map(chapter -> {
                    List<Lesson> allLessons = lessonService.getAllLessonsByChapterId(chapter.getId());
                    List<Lesson> selectedLessons = randomUtils.pickRandom(allLessons, 2);

                    List<String> lessonNames = selectedLessons.stream()
                            .map(Lesson::getName)
                            .toList();
                    return buildAIChapterRequest(chapter, lessonNames, exerciseTypes);
                })
                .toList();
    }

    private AIChapterRequest buildAIChapterRequest(Chapter chapter, List<String> lessonNames, List<String> exerciseTypes) {
        return AIChapterRequest.builder()
                .semester(chapter.getSemester())
                .chapterName(chapter.getName())
                .grade(chapter.getGrade().getName())
                .lessons(lessonNames)
                .exercise_types(exerciseTypes)
                .build();
    }

    private boolean hasData(List<?> list) {
        return list != null && !list.isEmpty();
    }
}
