package com.example.AIMath.modules.aimodel.service;

import com.example.AIMath.modules.aimodel.dto.request.AIModelResponse;
import com.example.AIMath.modules.aimodel.dto.request.AIModelUpDateStatusRequest;
import com.example.AIMath.modules.aimodel.dto.request.AIModelUpdateRequest;
import com.example.AIMath.modules.aimodel.entity.AIModel;
import com.example.AIMath.modules.aimodel.mapper.AIModelMapper;
import com.example.AIMath.modules.aimodel.repository.AIModelRepository;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AIModelService {
    AIModelRepository aiModelRepository;
    AIModelMapper aiModelMapper;
    @Transactional
    public AIModelResponse updateAIModel(AIModelUpdateRequest request, Long id)
    {
        AIModel aimodel = getAIModelOrThrow(id);
        aiModelMapper.updateAIModel(aimodel, request);
        return aiModelMapper.toAIModelResponse(aimodel);
    }
    @Transactional
    public AIModelResponse updateAIModelStatus(Long id, AIModelUpDateStatusRequest request)
    {
        AIModel aimodel = getAIModelOrThrow(id);
        aimodel.setActive(request.isActive());
        return aiModelMapper.toAIModelResponse(aimodel);
    }
    private AIModel getAIModelOrThrow(Long id){
        return aiModelRepository.findById(id)
                .orElseThrow(()-> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
}
