package com.mho.freelancetask.controller.dto;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mho.freelancetask.controller.dto.mapper.ConditionGroupMapper;
import com.mho.freelancetask.repository.model.ComparisonObjectType;
import com.mho.freelancetask.repository.model.ComparisonOperator;
import com.mho.freelancetask.repository.model.LogicalOperator;
import com.mho.freelancetask.repository.model.Condition;
import com.mho.freelancetask.repository.model.ConditionAggregation;
import com.mho.freelancetask.repository.model.ConditionGroup;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class ConditionGroupDTOTest {

    @Autowired
    private ConditionGroupMapper conditionGroupMapper;

    private final ObjectMapper objectMapper = new ObjectMapper().findAndRegisterModules();

    @Test
    void should_deserialize_json_and_map_to_condition_group() throws Exception {
        String json = """
                {
                  "logicalOperator": "AND",
                  "conditionAggregations": [
                    {
                      "logicalOperator": "OR",
                      "conditions": [
                        {
                          "comparisonObjectType": "RESULT",
                          "comparisonOperator": "GREATER_THAN",
                          "comparisonValue": 100
                        }
                      ]
                    }
                  ]
                }
                """;

        ConditionGroupDTO dto = objectMapper.readValue(json, ConditionGroupDTO.class);
        ConditionGroup conditionGroup = conditionGroupMapper.toEntityFromRequest(dto);

        assertNotNull(conditionGroup);
        assertEquals(LogicalOperator.AND, conditionGroup.getLogicalOperator());
        assertNotNull(conditionGroup.getConditionAggregations());
        assertEquals(1, conditionGroup.getConditionAggregations().size());
        assertEquals(LogicalOperator.OR, conditionGroup.getConditionAggregations().getFirst().getLogicalOperator());
    }

    @Test
    void should_create_dto_from_condition_group() {
        Condition condition = new Condition();
        condition.setComparisonObjectType(ComparisonObjectType.RESULT);
        condition.setComparisonOperator(ComparisonOperator.EQUALS);
        condition.setComparisonValue(new BigDecimal("25"));

        ConditionAggregation conditionAggregation = new ConditionAggregation();
        conditionAggregation.setLogicalOperator(LogicalOperator.OR);
        conditionAggregation.setConditions(List.of(condition));

        ConditionGroup conditionGroup = new ConditionGroup();
        conditionGroup.setLogicalOperator(LogicalOperator.AND);
        conditionGroup.setConditionAggregations(List.of(conditionAggregation));

        ConditionGroupDTO dto = conditionGroupMapper.toResponseDto(conditionGroup);

        assertNotNull(dto);
        assertEquals(LogicalOperator.AND, dto.getLogicalOperator());
        assertNotNull(dto.getConditionAggregations());
        assertEquals(1, dto.getConditionAggregations().size());
        assertEquals(LogicalOperator.OR, dto.getConditionAggregations().getFirst().getLogicalOperator());
    }
}

