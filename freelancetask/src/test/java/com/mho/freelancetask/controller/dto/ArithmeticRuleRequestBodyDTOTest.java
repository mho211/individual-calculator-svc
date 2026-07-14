package com.mho.freelancetask.controller.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mho.freelancetask.controller.dto.mapper.ArithmeticRuleMapper;
import com.mho.freelancetask.repository.model.Action;
import com.mho.freelancetask.repository.model.ArithmeticOperation;
import com.mho.freelancetask.repository.model.ArithmeticRule;
import com.mho.freelancetask.repository.model.ManipulationValueType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class ArithmeticRuleRequestBodyDTOTest {

    @Autowired
    private ArithmeticRuleMapper arithmeticRuleMapper;

    private final ObjectMapper objectMapper = new ObjectMapper().findAndRegisterModules();

    @Test
    void should_deserialize_json_and_map_to_arithmetic_rule() throws Exception {
        String json = """
                {
                  "name": "Result discount",
                  "description": "Applies 10 percent discount on result",
                  "action": {
                    "arithmeticOperation": "MULTIPLICATION",
                    "manipulationValueType": "RESULT",
                    "manipulationValue": 0.9
                  }
                }
                """;

        ArithmeticRuleRequestBodyDTO dto = objectMapper.readValue(json, ArithmeticRuleRequestBodyDTO.class);
        ArithmeticRule arithmeticRule = arithmeticRuleMapper.toEntityFromRequest(dto);

        assertNotNull(arithmeticRule);
        assertEquals("Result discount", arithmeticRule.getName());
        assertEquals("Applies 10 percent discount on result", arithmeticRule.getDescription());
        assertNotNull(arithmeticRule.getAction());
        assertEquals(ArithmeticOperation.MULTIPLICATION, arithmeticRule.getAction().getArithmeticOperation());
        assertEquals(ManipulationValueType.RESULT, arithmeticRule.getAction().getManipulationValueType());
        assertEquals(new BigDecimal("0.9"), arithmeticRule.getAction().getManipulationValue());
    }

    @Test
    void should_create_dto_from_arithmetic_rule() {
        ArithmeticRule arithmeticRule = new ArithmeticRule();
        arithmeticRule.setId(UUID.randomUUID());
        arithmeticRule.setName("Rule name");
        arithmeticRule.setDescription("Rule description");

        Action action = new Action();
        action.setArithmeticOperation(ArithmeticOperation.ADDITION);
        action.setManipulationValueType(ManipulationValueType.FIRST_OPERAND);
        action.setManipulationValue(new BigDecimal("1.0"));
        arithmeticRule.setAction(action);

        ArithmeticRuleDTO dto = arithmeticRuleMapper.toResponseDto(arithmeticRule);

        assertNotNull(dto);
        assertEquals("Rule name", dto.getName());
        assertEquals("Rule description", dto.getDescription());
        assertNotNull(dto.getAction());
        assertEquals(ArithmeticOperation.ADDITION, dto.getAction().getArithmeticOperation());
        assertEquals(ManipulationValueType.FIRST_OPERAND, dto.getAction().getManipulationValueType());
        assertEquals(new BigDecimal("1.0"), dto.getAction().getManipulationValue());
    }
}

