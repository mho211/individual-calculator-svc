package com.mho.freelancetask.controller.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mho.freelancetask.controller.dto.mapper.ActionMapper;
import com.mho.freelancetask.repository.model.Action;
import com.mho.freelancetask.repository.model.ArithmeticOperation;
import com.mho.freelancetask.repository.model.ManipulationValueType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class ActionDTOTest {

    @Autowired
    private ActionMapper actionMapper;

    private final ObjectMapper objectMapper = new ObjectMapper().findAndRegisterModules();

    @Test
    void should_deserialize_json_and_map_to_action() throws Exception {
        String json = """
                {
                  "arithmeticOperation": "MULTIPLICATION",
                  "manipulationValueType": "RESULT",
                  "manipulationValue": 0.9
                }
                """;

        ActionDTO dto = objectMapper.readValue(json, ActionDTO.class);
        Action action = actionMapper.toEntityFromRequest(dto);

        assertNotNull(action);
        assertEquals(ArithmeticOperation.MULTIPLICATION, action.getArithmeticOperation());
        assertEquals(ManipulationValueType.RESULT, action.getManipulationValueType());
        assertEquals(new BigDecimal("0.9"), action.getManipulationValue());
    }

    @Test
    void should_create_dto_from_action() {
        Action action = new Action();
        action.setArithmeticOperation(ArithmeticOperation.DIVISION);
        action.setManipulationValueType(ManipulationValueType.SECOND_OPERAND);
        action.setManipulationValue(new BigDecimal("2.0"));

        ActionDTO dto = actionMapper.toResponseDto(action);

        assertNotNull(dto);
        assertEquals(ArithmeticOperation.DIVISION, dto.getArithmeticOperation());
        assertEquals(ManipulationValueType.SECOND_OPERAND, dto.getManipulationValueType());
        assertEquals(new BigDecimal("2.0"), dto.getManipulationValue());
    }
}

