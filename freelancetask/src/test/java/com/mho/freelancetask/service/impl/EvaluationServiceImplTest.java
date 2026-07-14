package com.mho.freelancetask.service.impl;

import com.mho.freelancetask.repository.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EvaluationServiceImplTest {

    private EvaluationServiceImpl evaluationService;

    @BeforeEach
    void setUp() {
        evaluationService = new EvaluationServiceImpl();
    }

    @Test
    void it_should_evaluate_equals_operator_for_first_operand() {
        Condition condition = new Condition();
        condition.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        condition.setComparisonOperator(ComparisonOperator.EQUALS);
        condition.setComparisonValue(BigDecimal.valueOf(5));

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.AND);
        agg.setConditions(List.of(condition));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_evaluate_equals_operator_false_for_first_operand() {
        Condition condition = new Condition();
        condition.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        condition.setComparisonOperator(ComparisonOperator.EQUALS);
        condition.setComparisonValue(BigDecimal.valueOf(5));

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(3), BigDecimal.valueOf(2));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.AND);
        agg.setConditions(List.of(condition));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertFalse(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_evaluate_not_equals_operator() {
        Condition condition = new Condition();
        condition.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        condition.setComparisonOperator(ComparisonOperator.NOT_EQUALS);
        condition.setComparisonValue(BigDecimal.valueOf(5));

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(3), BigDecimal.valueOf(2));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.AND);
        agg.setConditions(List.of(condition));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_evaluate_greater_than_operator() {
        Condition condition = new Condition();
        condition.setComparisonObjectType(ComparisonObjectType.SECOND_OPERAND);
        condition.setComparisonOperator(ComparisonOperator.GREATER_THAN);
        condition.setComparisonValue(BigDecimal.valueOf(2));

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.AND);
        agg.setConditions(List.of(condition));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_evaluate_greater_than_operator_false() {
        Condition condition = new Condition();
        condition.setComparisonObjectType(ComparisonObjectType.SECOND_OPERAND);
        condition.setComparisonOperator(ComparisonOperator.GREATER_THAN);
        condition.setComparisonValue(BigDecimal.valueOf(5));

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.AND);
        agg.setConditions(List.of(condition));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertFalse(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_evaluate_greater_or_equals_operator() {
        Condition condition = new Condition();
        condition.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        condition.setComparisonOperator(ComparisonOperator.GREATER_OR_EQUALS);
        condition.setComparisonValue(BigDecimal.valueOf(5));

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.MULTIPLICATION, BigDecimal.valueOf(5), BigDecimal.valueOf(2));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.AND);
        agg.setConditions(List.of(condition));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_evaluate_less_than_operator() {
        Condition condition = new Condition();
        condition.setComparisonObjectType(ComparisonObjectType.SECOND_OPERAND);
        condition.setComparisonOperator(ComparisonOperator.LESS_THAN);
        condition.setComparisonValue(BigDecimal.valueOf(5));

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(10), BigDecimal.valueOf(2));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.AND);
        agg.setConditions(List.of(condition));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_evaluate_less_or_equals_operator() {
        Condition condition = new Condition();
        condition.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        condition.setComparisonOperator(ComparisonOperator.LESS_OR_EQUALS);
        condition.setComparisonValue(BigDecimal.valueOf(5));

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.SUBTRACTION, BigDecimal.valueOf(5), BigDecimal.valueOf(2));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.AND);
        agg.setConditions(List.of(condition));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }


    @Test
    void it_should_evaluate_and_operator_all_true() {
        Condition condition1 = new Condition();
        condition1.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        condition1.setComparisonOperator(ComparisonOperator.EQUALS);
        condition1.setComparisonValue(BigDecimal.valueOf(5));

        Condition condition2 = new Condition();
        condition2.setComparisonObjectType(ComparisonObjectType.SECOND_OPERAND);
        condition2.setComparisonOperator(ComparisonOperator.EQUALS);
        condition2.setComparisonValue(BigDecimal.valueOf(3));

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.AND);
        agg.setConditions(List.of(condition1, condition2));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_evaluate_and_operator_one_false() {
        Condition condition1 = new Condition();
        condition1.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        condition1.setComparisonOperator(ComparisonOperator.EQUALS);
        condition1.setComparisonValue(BigDecimal.valueOf(5));

        Condition condition2 = new Condition();
        condition2.setComparisonObjectType(ComparisonObjectType.SECOND_OPERAND);
        condition2.setComparisonOperator(ComparisonOperator.EQUALS);
        condition2.setComparisonValue(BigDecimal.valueOf(5)); // will be false since second operand is 3

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.AND);
        agg.setConditions(List.of(condition1, condition2));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertFalse(evaluationService.hasRuleToBeApplied(ctx, rule));
    }


    @Test
    void it_should_evaluate_or_operator_one_true() {
        Condition condition1 = new Condition();
        condition1.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        condition1.setComparisonOperator(ComparisonOperator.EQUALS);
        condition1.setComparisonValue(BigDecimal.valueOf(10)); // false

        Condition condition2 = new Condition();
        condition2.setComparisonObjectType(ComparisonObjectType.SECOND_OPERAND);
        condition2.setComparisonOperator(ComparisonOperator.EQUALS);
        condition2.setComparisonValue(BigDecimal.valueOf(3)); // true

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.OR);
        agg.setConditions(List.of(condition1, condition2));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_evaluate_or_operator_all_false() {
        Condition condition1 = new Condition();
        condition1.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        condition1.setComparisonOperator(ComparisonOperator.EQUALS);
        condition1.setComparisonValue(BigDecimal.valueOf(10));

        Condition condition2 = new Condition();
        condition2.setComparisonObjectType(ComparisonObjectType.SECOND_OPERAND);
        condition2.setComparisonOperator(ComparisonOperator.EQUALS);
        condition2.setComparisonValue(BigDecimal.valueOf(7));

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.OR);
        agg.setConditions(List.of(condition1, condition2));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertFalse(evaluationService.hasRuleToBeApplied(ctx, rule));
    }


    @Test
    void it_should_evaluate_arithmetic_operation_comparison() {
        Condition condition = new Condition();
        condition.setComparisonObjectType(ComparisonObjectType.ARITHMETIC_OPERATION);
        condition.setComparisonOperator(ComparisonOperator.EQUALS);
        condition.setComparisonArithmeticOperation(ArithmeticOperation.MULTIPLICATION);

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.MULTIPLICATION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.AND);
        agg.setConditions(List.of(condition));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_evaluate_arithmetic_operation_comparison_false() {
        Condition condition = new Condition();
        condition.setComparisonObjectType(ComparisonObjectType.ARITHMETIC_OPERATION);
        condition.setComparisonOperator(ComparisonOperator.EQUALS);
        condition.setComparisonArithmeticOperation(ArithmeticOperation.DIVISION);

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.MULTIPLICATION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.AND);
        agg.setConditions(List.of(condition));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertFalse(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_evaluate_multiple_aggregations_with_and() {
        // Aggregation 1: first operand equals 5
        Condition c1 = new Condition();
        c1.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        c1.setComparisonOperator(ComparisonOperator.EQUALS);
        c1.setComparisonValue(BigDecimal.valueOf(5));

        ConditionAggregation agg1 = new ConditionAggregation();
        agg1.setLogicalOperator(LogicalOperator.AND);
        agg1.setConditions(List.of(c1));

        // Aggregation 2: second operand equals 3
        Condition c2 = new Condition();
        c2.setComparisonObjectType(ComparisonObjectType.SECOND_OPERAND);
        c2.setComparisonOperator(ComparisonOperator.EQUALS);
        c2.setComparisonValue(BigDecimal.valueOf(3));

        ConditionAggregation agg2 = new ConditionAggregation();
        agg2.setLogicalOperator(LogicalOperator.AND);
        agg2.setConditions(List.of(c2));

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg1, agg2));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_evaluate_multiple_aggregations_with_or() {
        // Aggregation 1: first operand equals 10 (false)
        Condition c1 = new Condition();
        c1.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        c1.setComparisonOperator(ComparisonOperator.EQUALS);
        c1.setComparisonValue(BigDecimal.valueOf(10));

        ConditionAggregation agg1 = new ConditionAggregation();
        agg1.setLogicalOperator(LogicalOperator.AND);
        agg1.setConditions(List.of(c1));

        // Aggregation 2: second operand equals 3 (true)
        Condition c2 = new Condition();
        c2.setComparisonObjectType(ComparisonObjectType.SECOND_OPERAND);
        c2.setComparisonOperator(ComparisonOperator.EQUALS);
        c2.setComparisonValue(BigDecimal.valueOf(3));

        ConditionAggregation agg2 = new ConditionAggregation();
        agg2.setLogicalOperator(LogicalOperator.AND);
        agg2.setConditions(List.of(c2));

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.OR);
        group.setConditionAggregations(List.of(agg1, agg2));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }


    @Test
    void it_should_return_true_for_null_condition_group() {
        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(null);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_return_true_for_empty_condition_aggregations() {
        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of());

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_return_true_for_null_conditions() {
        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ConditionAggregation agg = new ConditionAggregation();
        agg.setLogicalOperator(LogicalOperator.AND);
        agg.setConditions(null);

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(List.of(agg));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }

    @Test
    void it_should_evaluate_complex_nested_conditions() {
        // (first > 2 AND second < 10) OR (first == 5)

        // Aggregation 1: first > 2 AND second < 10
        Condition c1 = new Condition();
        c1.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        c1.setComparisonOperator(ComparisonOperator.GREATER_THAN);
        c1.setComparisonValue(BigDecimal.valueOf(2));

        Condition c2 = new Condition();
        c2.setComparisonObjectType(ComparisonObjectType.SECOND_OPERAND);
        c2.setComparisonOperator(ComparisonOperator.LESS_THAN);
        c2.setComparisonValue(BigDecimal.valueOf(10));

        ConditionAggregation agg1 = new ConditionAggregation();
        agg1.setLogicalOperator(LogicalOperator.AND);
        agg1.setConditions(List.of(c1, c2));

        // Aggregation 2: first == 5
        Condition c3 = new Condition();
        c3.setComparisonObjectType(ComparisonObjectType.FIRST_OPERAND);
        c3.setComparisonOperator(ComparisonOperator.EQUALS);
        c3.setComparisonValue(BigDecimal.valueOf(5));

        ConditionAggregation agg2 = new ConditionAggregation();
        agg2.setLogicalOperator(LogicalOperator.AND);
        agg2.setConditions(List.of(c3));

        CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));

        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.OR);
        group.setConditionAggregations(List.of(agg1, agg2));

        ArithmeticRule rule = new ArithmeticRule();
        rule.setConditionGroup(group);

        assertTrue(evaluationService.hasRuleToBeApplied(ctx, rule));
    }
}

