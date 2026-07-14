package com.mho.freelancetask.model;

import com.mho.freelancetask.repository.model.*;
import com.mho.freelancetask.service.ArithmeticRuleCRUDService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.ActiveProfiles;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.util.List;

@SpringBootTest
@Testcontainers
@ActiveProfiles("integration")
public class ArithmeticRuleRepositoryIT {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:17");

    @Autowired
    DataSource dataSource;

    @Autowired
    ArithmeticRuleCRUDService arithmeticRuleCRUDService;

    @Test
    void shouldUsePostgres() throws Exception {
        try (Connection connection = dataSource.getConnection()) {
            String databaseProduct = connection.getMetaData().getDatabaseProductName();

            Assertions.assertEquals("PostgreSQL", databaseProduct);
        }
    }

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

        arithmeticRule.setConditionGroup(conditionGroup);
        arithmeticRule.setAction(action);

        ArithmeticRule result = arithmeticRuleCRUDService.createArithmeticRule(arithmeticRule);
        Assertions.assertEquals(arithmeticRule.getId(), result.getId());
    }

}
