package com.mho.freelancetask.controller.dto.mapper;

import com.mho.freelancetask.controller.dto.ConditionGroupDTO;
import com.mho.freelancetask.repository.model.ConditionGroup;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ConditionAggregationMapper.class})
public interface ConditionGroupMapper {

    @Mapping(target = "id", ignore = true)
    ConditionGroup toEntityFromRequest(ConditionGroupDTO conditionGroupDTO);

    ConditionGroupDTO toResponseDto(ConditionGroup conditionGroup);
}

