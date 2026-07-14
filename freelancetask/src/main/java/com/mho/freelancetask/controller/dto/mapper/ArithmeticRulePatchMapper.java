package com.mho.freelancetask.controller.dto.mapper;

import com.mho.freelancetask.controller.dto.ArithmeticRulePatchDTO;
import com.mho.freelancetask.repository.model.ArithmeticRule;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", uses = {ActionMapper.class, ConditionGroupMapper.class})
public interface ArithmeticRulePatchMapper {

    /**
     * Applies non-null fields from the patch DTO onto an existing ArithmeticRule.
     * Null fields in the patch DTO are ignored and the existing value is kept.
     * id, createdAt and updatedAt are never modified via patch.
     */
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void patchArithmeticRule(ArithmeticRulePatchDTO patchDTO, @MappingTarget ArithmeticRule arithmeticRule);
}


