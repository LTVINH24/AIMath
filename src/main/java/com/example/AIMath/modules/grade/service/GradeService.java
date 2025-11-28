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
            Grade grade = gradeRepository.findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Grade not found"));

        return gradeMapper.toResponse(grade);
    }

    public GradeResponse createGrade(GradeCreateRequest request) {
        if (gradeRepository.existsByCode(request.getCode())) {
            throw new IllegalArgumentException("Grade code already exists");
        }

        Grade grade = gradeMapper.toEntity(request);

        return gradeMapper.toResponse(gradeRepository.save(grade));
    }

    public GradeResponse updateGrade(Long id, GradeUpdateRequest request) {
        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Grade not found"));

        gradeMapper.updateEntityFromRequest(request, grade);

        return gradeMapper.toResponse(gradeRepository.save(grade));
    }

    public void deleteGrade(Long id) {
        if (!gradeRepository.existsById(id)) {
            throw new EntityNotFoundException("Grade not found");
        }
        gradeRepository.deleteById(id);
    }
}
