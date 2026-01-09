package com.example.AIMath.modules.aimodel.service;

import com.example.AIMath.modules.aimodel.dto.response.AIModelResponse;
import com.example.AIMath.modules.aimodel.dto.request.AIModelUpdateStatusRequest;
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

import java.util.List;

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
    public AIModelResponse updateAIModelStatus(Long id, AIModelUpdateStatusRequest request)
    {
        AIModel aimodel = getAIModelOrThrow(id);
        aimodel.setActive(request.isActive());
        return aiModelMapper.toAIModelResponse(aimodel);
    }
    public List<AIModelResponse> getAllAIModels()
    {
        return aiModelRepository.findAll().stream()
                .map(aiModelMapper::toAIModelResponse)
                .toList();
    }
    public List<AIModelResponse> getAllAIModelsForUser()
    {
        return aiModelRepository.findAllByActiveTrue().stream()
                .map(aiModelMapper::toAIModelResponse)
                .toList();
    }
    public AIModel getAIModelOrThrow(Long id){
        return aiModelRepository.findById(id)
                .orElseThrow(()-> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
    public AIModel getAIModelByModelKey(String modelName){
        return aiModelRepository.findByModelKey(modelName)
                .orElseThrow(()-> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
    public void checkAIModelIsActive(String modelKey){
        boolean exists = aiModelRepository.existsByModelKeyAndActiveTrue(modelKey);
        if(!exists){
            throw new  AppException(ErrorCode.RESOURCE_IS_INACTIVE);
        }
    }
}
