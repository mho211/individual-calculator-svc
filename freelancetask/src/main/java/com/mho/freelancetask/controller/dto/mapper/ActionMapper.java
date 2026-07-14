package com.mho.freelancetask.controller.dto.mapper;

import com.mho.freelancetask.controller.dto.ActionDTO;
import com.mho.freelancetask.repository.model.Action;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ActionMapper {

    @Mapping(target = "id", ignore = true)
    Action toEntityFromRequest(ActionDTO actionDTO);

    ActionDTO toResponseDto(Action action);
}

