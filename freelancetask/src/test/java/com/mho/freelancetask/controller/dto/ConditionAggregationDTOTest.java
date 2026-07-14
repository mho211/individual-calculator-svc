package com.mho.freelancetask.controller.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mho.freelancetask.controller.dto.mapper.ConditionAggregationMapper;
import com.mho.freelancetask.repository.model.ComparisonObjectType;
import com.mho.freelancetask.repository.model.ComparisonOperator;
import com.mho.freelancetask.repository.model.LogicalOperator;
import com.mho.freelancetask.repository.model.Condition;
import com.mho.freelancetask.repository.model.ConditionAggregation;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class ConditionAggregationDTOTest {

    @Autowired
    private ConditionAggregationMapper conditionAggregationMapper;

    private final ObjectMapper objectMapper = new ObjectMapper().findAndRegisterModules();

    @Test
    void should_deserialize_json_and_map_to_condition_aggregation() throws Exception {
        String json = """
                {
                  "logicalOperator": "AND",
                  "conditions": [
                    {
                      "comparisonObjectType": "RESULT",
                      "comparisonOperator": "GREATER_THAN",
                      "comparisonValue": 100
                    },
                    {
                      "comparisonObjectType": "FIRST_OPERAND",
                      "comparisonOperator": "LESS_THAN",
                      "comparisonValue": 50
                    }
                  ]
                }
                """;

        ConditionAggregationDTO dto = objectMapper.readValue(json, ConditionAggregationDTO.class);
        ConditionAggregation conditionAggregation = conditionAggregationMapper.toEntityFromRequest(dto);

        assertNotNull(conditionAggregation);
        assertEquals(LogicalOperator.AND, conditionAggregation.getLogicalOperator());
        assertNotNull(conditionAggregation.getConditions());
        assertEquals(2, conditionAggregation.getConditions().size());
        assertEquals(ComparisonObjectType.RESULT, conditionAggregation.getConditions().get(0).getComparisonObjectType());
        assertEquals(ComparisonObjectType.FIRST_OPERAND, conditionAggregation.getConditions().get(1).getComparisonObjectType());
    }

    @Test
    void should_create_dto_from_condition_aggregation() {
        Condition condition1 = new Condition();
        condition1.setComparisonObjectType(ComparisonObjectType.RESULT);
        condition1.setComparisonOperator(ComparisonOperator.EQUALS);
        condition1.setComparisonValue(new BigDecimal("25"));

        ConditionAggregation conditionAggregation = new ConditionAggregation();
        conditionAggregation.setLogicalOperator(LogicalOperator.OR);
        conditionAggregation.setConditions(List.of(condition1));

        ConditionAggregationDTO dto = conditionAggregationMapper.toResponseDto(conditionAggregation);

        assertNotNull(dto);
        assertEquals(LogicalOperator.OR, dto.getLogicalOperator());
        assertNotNull(dto.getConditions());
        assertEquals(1, dto.getConditions().size());
        assertEquals(ComparisonObjectType.RESULT, dto.getConditions().getFirst().getComparisonObjectType());
    }
}

