package com.mho.freelancetask.controller.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mho.freelancetask.controller.dto.mapper.ConditionMapper;
import com.mho.freelancetask.repository.model.ArithmeticOperation;
import com.mho.freelancetask.repository.model.ComparisonObjectType;
import com.mho.freelancetask.repository.model.ComparisonOperator;
import com.mho.freelancetask.repository.model.Condition;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class ConditionDTOTest {

    @Autowired
    private ConditionMapper conditionMapper;

    private final ObjectMapper objectMapper = new ObjectMapper().findAndRegisterModules();

    @Test
    void should_deserialize_json_and_map_to_condition() throws Exception {
        String json = """
                {
                  "comparisonObjectType": "RESULT",
                  "comparisonOperator": "GREATER_THAN",
                  "comparisonValue": 100,
                  "comparisonArithmeticOperation": "ADDITION"
                }
                """;

        ConditionDTO dto = objectMapper.readValue(json, ConditionDTO.class);
        Condition condition = conditionMapper.toEntityFromRequest(dto);

        assertNotNull(condition);
        assertEquals(ComparisonObjectType.RESULT, condition.getComparisonObjectType());
        assertEquals(ComparisonOperator.GREATER_THAN, condition.getComparisonOperator());
        assertEquals(new BigDecimal("100"), condition.getComparisonValue());
        assertEquals(ArithmeticOperation.ADDITION, condition.getComparisonArithmeticOperation());
    }

    @Test
    void should_create_dto_from_condition() {
        Condition condition = new Condition();
        condition.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        condition.setComparisonOperator(ComparisonOperator.LESS_OR_EQUALS);
        condition.setComparisonValue(new BigDecimal("50"));
        condition.setComparisonArithmeticOperation(ArithmeticOperation.SUBTRACTION);

        ConditionDTO dto = conditionMapper.toResponseDto(condition);

        assertNotNull(dto);
        assertEquals(ComparisonObjectType.FIRST_OPERAND, dto.getComparisonObjectType());
        assertEquals(ComparisonOperator.LESS_OR_EQUALS, dto.getComparisonOperator());
        assertEquals(new BigDecimal("50"), dto.getComparisonValue());
        assertEquals(ArithmeticOperation.SUBTRACTION, dto.getComparisonArithmeticOperation());
    }
}

