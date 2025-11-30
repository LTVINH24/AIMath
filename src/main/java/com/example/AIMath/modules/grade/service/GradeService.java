package com.example.AIMath.modules.grade.service;

import com.example.AIMath.modules.grade.dto.request.GradeCreationRequest;
import com.example.AIMath.modules.grade.dto.request.GradeUpdateRequest;
import com.example.AIMath.modules.grade.dto.response.GradeResponse;
import com.example.AIMath.modules.grade.entity.Grade;
import com.example.AIMath.modules.grade.mapper.GradeMapper;
import com.example.AIMath.modules.grade.repository.GradeRepository;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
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
                        .orElseThrow(() -> new AppException(ErrorCode.ERROR_FIND_RESOURCE));
        return gradeMapper.toResponse(grade);
    }

    public GradeResponse createGrade(GradeCreationRequest request) {


        Grade grade = gradeMapper.toEntity(request);

        return gradeMapper.toResponse(gradeRepository.save(grade));
    }

    public GradeResponse updateGrade(GradeUpdateRequest request) {
        Grade grade = gradeRepository.findById(request.getId())
                .orElseThrow(() -> new AppException(ErrorCode.RESOURCE_NOT_FOUND));

        gradeMapper.updateEntityFromRequest(request, grade);

        return gradeMapper.toResponse(gradeRepository.save(grade));
    }

    public void deleteGrade(Long id) {
        if (!gradeRepository.existsById(id)) {
            throw new AppException(ErrorCode.RESOURCE_NOT_FOUND);
        }
        gradeRepository.deleteById(id);
    }
}
