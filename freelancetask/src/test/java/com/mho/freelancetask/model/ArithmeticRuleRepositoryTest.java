package com.mho.freelancetask.model;

import com.mho.freelancetask.config.JpaConfig;
import com.mho.freelancetask.repository.ArithmeticRuleRepository;
import com.mho.freelancetask.repository.model.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;
import java.util.List;

@DataJpaTest
@Import(JpaConfig.class)
public class ArithmeticRuleRepositoryTest {

    @Autowired
    ArithmeticRuleRepository arithmeticRuleRepository;

    @Test
    void it_should_be_created_an_arithmetic_rule() {
        Action action = new Action();
        action.setArithmeticOperation(ArithmeticOperation.ADDITION);
        action.setManipulationValue(new BigDecimal(5));
        action.setManipulationValueType(ManipulationValueType.SECOND_OPERAND);

        Condition condition = new Condition();
        ConditionAggregation conditionAggregation = new ConditionAggregation();
        ConditionGroup conditionGroup = new ConditionGroup();
        ArithmeticRule arithmeticRule = new ArithmeticRule();

        condition.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        condition.setComparisonOperator(ComparisonOperator.EQUALS);
        condition.setComparisonValue(new BigDecimal(10));
        condition.setConditionAggregation(conditionAggregation);
        condition.setComparisonArithmeticOperation(ArithmeticOperation.ADDITION);

        conditionAggregation.setLogicalOperator(LogicalOperator.AND);
        conditionAggregation.setConditions(List.of(condition));
        conditionAggregation.setConditionGroup(conditionGroup);

        conditionGroup.setLogicalOperator(LogicalOperator.AND);
        conditionGroup.setConditionAggregations(List.of(conditionAggregation));

        arithmeticRule.setName("Test Rule");
        arithmeticRule.setDescription("Test Description");
        arithmeticRule.setConditionGroup(conditionGroup);
        arithmeticRule.setAction(action);

        ArithmeticRule dbRule = arithmeticRuleRepository.saveAndFlush(arithmeticRule);
        ConditionGroup dbConditionGroup = dbRule.getConditionGroup();
        ConditionAggregation dbConditionAggregation = dbConditionGroup.getConditionAggregations().getFirst();
        Condition dbCondition = dbConditionAggregation.getConditions().getFirst();

        Assertions.assertEquals(arithmeticRule.getId(), dbRule.getId());
        Assertions.assertEquals(LogicalOperator.AND, dbConditionGroup.getLogicalOperator());
        Assertions.assertEquals(LogicalOperator.AND, dbConditionAggregation.getLogicalOperator());
        Assertions.assertEquals(ComparisonOperator.EQUALS, dbCondition.getComparisonOperator());
    }
}
