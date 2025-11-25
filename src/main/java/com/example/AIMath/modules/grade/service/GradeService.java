package com.example.AIMath.modules.grade.service;

import com.example.AIMath.modules.grade.dto.request.GradeCreateRequest;
import com.example.AIMath.modules.grade.dto.request.GradeUpdateRequest;
import com.example.AIMath.modules.grade.dto.response.GradeResponse;
import com.example.AIMath.modules.grade.entity.Grade;
import com.example.AIMath.modules.grade.mapper.GradeMapper;
import com.example.AIMath.modules.grade.repository.GradeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class GradeService {

    private final GradeRepository gradeRepository;
    private final GradeMapper gradeMapper;

    public List<GradeResponse> getAllGrades() {
        return gradeRepository.findAll()
                .stream()
                .map(gradeMapper::toResponse)
                .toList();
    }

    public GradeResponse getGrade(Long id) {
        return gradeMapper.toResponse(
                gradeRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Grade not found"))
        );
    }

    public GradeResponse createGrade(GradeCreateRequest request) {
        if (gradeRepository.existsByCode(request.getCode())) {
            throw new IllegalArgumentException("Grade code already exists");
        }

        Grade grade = Grade.builder()
                .name(request.getName())
                .code(request.getCode())
                .description(request.getDescription())
                .displayOrder(request.getDisplayOrder())
                .isActive(request.getIsActive())
                .iconUrl(request.getIconUrl())
                .colorCode(request.getColorCode())
                .build();

        return gradeMapper.toResponse(gradeRepository.save(grade));
    }

    public GradeResponse updateGrade(Long id, GradeUpdateRequest request) {
        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Grade not found"));

        if (request.getName() != null) {
            grade.setName(request.getName());
        }

        if (request.getDescription() != null) {
            grade.setDescription(request.getDescription());
        }

        if (request.getDisplayOrder() != null) {
            grade.setDisplayOrder(request.getDisplayOrder());
        }

        if (request.getIsActive() != null) {
            grade.setIsActive(request.getIsActive());
        }

        if (request.getIconUrl() != null) {
            grade.setIconUrl(request.getIconUrl());
        }

        if (request.getColorCode() != null) {
            grade.setColorCode(request.getColorCode());
        }

        return gradeMapper.toResponse(gradeRepository.save(grade));
    }

    public void deleteGrade(Long id) {
        if (!gradeRepository.existsById(id)) {
            throw new EntityNotFoundException("Grade not found");
        }
        gradeRepository.deleteById(id);
    }
}
