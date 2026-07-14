package com.mho.freelancetask.controller.dto.mapper;

import com.mho.freelancetask.controller.dto.ConditionDTO;
import com.mho.freelancetask.repository.model.Condition;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ConditionMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "conditionAggregation", ignore = true)
    Condition toEntityFromRequest(ConditionDTO conditionDTO);

    ConditionDTO toResponseDto(Condition condition);
}

