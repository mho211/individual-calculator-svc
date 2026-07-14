package com.mho.freelancetask.controller.dto.mapper;

import com.mho.freelancetask.controller.dto.ArithmeticRuleDTO;
import com.mho.freelancetask.controller.dto.ArithmeticRuleRequestBodyDTO;
import com.mho.freelancetask.repository.model.ArithmeticRule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ActionMapper.class, ConditionGroupMapper.class})
public interface ArithmeticRuleMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    ArithmeticRule toEntityFromRequest(ArithmeticRuleRequestBodyDTO arithmeticRuleRequestBodyDTO);

    ArithmeticRuleDTO toResponseDto(ArithmeticRule arithmeticRule);
}

