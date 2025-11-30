package com.example.AIMath.modules.lesson.controller;


import com.example.AIMath.modules.lesson.dto.request.LessonCreationRequest;
import com.example.AIMath.modules.lesson.dto.response.LessonResponse;
import com.example.AIMath.modules.lesson.service.LessonService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/lessons")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class AdminLessonController {
    LessonService lessonService;
    @PostMapping
    LessonResponse createLesson(@RequestBody @Valid LessonCreationRequest request) {
        System.out.println(request.toString());
        return lessonService.createLesson(request);
    }
}
