package com.mho.freelancetask.controller.dto.mapper;

import com.mho.freelancetask.controller.dto.ConditionAggregationDTO;
import com.mho.freelancetask.repository.model.ConditionAggregation;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ConditionMapper.class})
public interface ConditionAggregationMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "conditionGroup", ignore = true)
    ConditionAggregation toEntityFromRequest(ConditionAggregationDTO conditionAggregationDTO);

    ConditionAggregationDTO toResponseDto(ConditionAggregation conditionAggregation);
}

