package com.example.AIMath.modules.aimodel.mapper;

import com.example.AIMath.modules.aimodel.dto.response.AIModelResponse;
import com.example.AIMath.modules.aimodel.dto.request.AIModelUpdateRequest;
import com.example.AIMath.modules.aimodel.entity.AIModel;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface AIModelMapper {
    void updateAIModel(@MappingTarget AIModel aimodel, AIModelUpdateRequest request);
    AIModelResponse toAIModelResponse(AIModel aiModel);
}
