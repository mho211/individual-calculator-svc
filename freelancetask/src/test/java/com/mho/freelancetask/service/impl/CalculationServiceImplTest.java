package com.mho.freelancetask.service.impl;

import com.mho.freelancetask.repository.ArithmeticRuleRepository;
import com.mho.freelancetask.repository.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CalculationServiceImplTest {

    @Spy
    private EvaluationServiceImpl evaluationService = new EvaluationServiceImpl();

    @Mock
    private ArithmeticRuleRepository arithmeticRuleRepository;

    @InjectMocks
    private CalculationServiceImpl calculationService;

    @BeforeEach
    void setUp() {
        assertNotNull(evaluationService);
    }

    @Nested
    class PlainOperationCalculationTests {

        @Test
        void it_should_calculate_without_rules_and_perform_plain_addition() {
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of());

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(3), BigDecimal.valueOf(2));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(5)));
        }

        @Test
        void it_should_calculate_without_rules_and_perform_plain_subtraction() {
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of());

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.SUBTRACTION, BigDecimal.valueOf(5), BigDecimal.valueOf(2));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(3)));
        }

        @Test
        void it_should_calculate_without_rules_and_perform_plain_division() {
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of());

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.DIVISION, BigDecimal.valueOf(6), BigDecimal.valueOf(3));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(2)));
        }

        @Test
        void it_should_calculate_without_rules_and_perform_plain_multiplication() {
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of());

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.MULTIPLICATION, BigDecimal.valueOf(6), BigDecimal.valueOf(3));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(18)));
        }
    }

    @Nested
    class AdditionCalculationTests {

        @Test
        void it_should_calculate_with_result_addition_rule_applies_result_manipulation() {
            ArithmeticRule rule = rule(action(ArithmeticOperation.ADDITION, ManipulationValueType.RESULT, BigDecimal.valueOf(4)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.MULTIPLICATION, BigDecimal.valueOf(3), BigDecimal.valueOf(2));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(10)));
        }

        @Test
        void it_should_calculate_with_first_operand_multiplication_applies_manipulation() {
            ArithmeticRule rule = rule(action(ArithmeticOperation.MULTIPLICATION, ManipulationValueType.FIRST_OPERAND, BigDecimal.valueOf(2)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.MULTIPLICATION, BigDecimal.valueOf(3), BigDecimal.valueOf(2));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(12)));
        }

        @Test
        void it_should_calculate_with_first_operand_subtraction_applies_manipulation() {
            ArithmeticRule rule = rule(action(ArithmeticOperation.SUBTRACTION, ManipulationValueType.FIRST_OPERAND, BigDecimal.valueOf(2)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(3), BigDecimal.valueOf(2));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(3)));
        }

        @Test
        void it_should_calculate_with_first_operand_division_applies_manipulation() {
            ArithmeticRule rule = rule(action(ArithmeticOperation.DIVISION, ManipulationValueType.FIRST_OPERAND, BigDecimal.valueOf(2)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(6), BigDecimal.valueOf(2));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(5)));
        }

        @Test
        void it_should_calculate_with_second_operand_addition_applies_manipulation() {
            ArithmeticRule rule = rule(action(ArithmeticOperation.ADDITION, ManipulationValueType.SECOND_OPERAND, BigDecimal.valueOf(5)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(3), BigDecimal.valueOf(2));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(10)));
        }

        @Test
        void it_should_calculate_with_second_operand_subtraction_applies_manipulation() {
            ArithmeticRule rule = rule(action(ArithmeticOperation.SUBTRACTION, ManipulationValueType.SECOND_OPERAND, BigDecimal.valueOf(2)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(3), BigDecimal.valueOf(5));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(6)));
        }

        @Test
        void it_should_calculate_with_second_operand_division_applies_manipulation() {
            ArithmeticRule rule = rule(action(ArithmeticOperation.DIVISION, ManipulationValueType.SECOND_OPERAND, BigDecimal.valueOf(2)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(3), BigDecimal.valueOf(6));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(6)));
        }

        @Test
        void it_should_calculate_with_multiple_result_operations_respects_order() {
            ArithmeticRule r1 = rule(action(ArithmeticOperation.MULTIPLICATION, ManipulationValueType.RESULT, BigDecimal.valueOf(2)));
            ArithmeticRule r2 = rule(action(ArithmeticOperation.ADDITION, ManipulationValueType.RESULT, BigDecimal.valueOf(3)));

            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(r1, r2));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.MULTIPLICATION, BigDecimal.valueOf(3), BigDecimal.valueOf(2));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(15)));
        }

        @Test
        void it_should_calculate_with_result_subtraction_applies_manipulation() {
            ArithmeticRule rule = rule(action(ArithmeticOperation.SUBTRACTION, ManipulationValueType.RESULT, BigDecimal.valueOf(2)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(3), BigDecimal.valueOf(2));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(3)));
        }

        @Test
        void it_should_calculate_with_result_division_applies_manipulation() {
            ArithmeticRule rule = rule(action(ArithmeticOperation.DIVISION, ManipulationValueType.RESULT, BigDecimal.valueOf(2)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.MULTIPLICATION, BigDecimal.valueOf(3), BigDecimal.valueOf(2));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(3)));
        }

        @Test
        void it_should_execute_subtraction_branch_when_rules_apply() {
            ArithmeticRule rule = rule(action(ArithmeticOperation.ADDITION, ManipulationValueType.RESULT, BigDecimal.ONE));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.SUBTRACTION, BigDecimal.valueOf(7), BigDecimal.valueOf(2));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(6)));
        }

        @Test
        void it_should_execute_division_branch_when_rules_apply() {
            ArithmeticRule rule = rule(action(ArithmeticOperation.ADDITION, ManipulationValueType.RESULT, BigDecimal.ONE));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.DIVISION, BigDecimal.valueOf(8), BigDecimal.valueOf(2));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(5)));
        }

        @Test
        void it_should_calculate_with_result_division_by_zero_throws() {
            ArithmeticRule rule = rule(action(ArithmeticOperation.DIVISION, ManipulationValueType.RESULT, BigDecimal.ZERO));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(1), BigDecimal.valueOf(2));

            assertThrows(IllegalArgumentException.class, () -> calculationService.calculate(ctx));
        }
    }

    @Nested
    class IntegrationTestsWithConditions {

        @Test
        void it_should_apply_rule_when_condition_matches() {
            ArithmeticRule rule = rule(group(List.of(aggregation(LogicalOperator.AND, List.of(condition(ComparisonObjectType.FIRST_OPERAND, ComparisonOperator.EQUALS, BigDecimal.valueOf(3), null))))), action(ArithmeticOperation.ADDITION, ManipulationValueType.RESULT, BigDecimal.valueOf(10)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(3), BigDecimal.valueOf(2));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(15)));
        }

        @Test
        void it_should_not_apply_rule_when_condition_does_not_match() {
            ArithmeticRule rule = rule(group(List.of(aggregation(LogicalOperator.AND, List.of(condition(ComparisonObjectType.FIRST_OPERAND, ComparisonOperator.EQUALS, BigDecimal.valueOf(3), null))))), action(ArithmeticOperation.ADDITION, ManipulationValueType.RESULT, BigDecimal.valueOf(10)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(2));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(7)));
        }

        @Test
        void it_should_apply_rule_with_greater_than_condition() {
            ArithmeticRule rule = rule(group(List.of(aggregation(LogicalOperator.AND, List.of(condition(ComparisonObjectType.SECOND_OPERAND, ComparisonOperator.GREATER_THAN, BigDecimal.valueOf(1), null))))), action(ArithmeticOperation.MULTIPLICATION, ManipulationValueType.RESULT, BigDecimal.valueOf(2)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            CalculationContext ctx = new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3));
            BigDecimal result = calculationService.calculate(ctx);

            assertEquals(0, result.compareTo(BigDecimal.valueOf(16)));
        }

        @Test
        void it_should_apply_rule_with_arithmetic_operation_condition() {
            ArithmeticRule rule = rule(group(List.of(aggregation(LogicalOperator.AND, List.of(condition(ComparisonObjectType.ARITHMETIC_OPERATION, ComparisonOperator.EQUALS, null, ArithmeticOperation.MULTIPLICATION))))), action(ArithmeticOperation.ADDITION, ManipulationValueType.RESULT, BigDecimal.valueOf(5)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            BigDecimal result1 = calculationService.calculate(new CalculationContext(ArithmeticOperation.MULTIPLICATION, BigDecimal.valueOf(3), BigDecimal.valueOf(2)));
            assertEquals(0, result1.compareTo(BigDecimal.valueOf(11)));

            BigDecimal result2 = calculationService.calculate(new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(3), BigDecimal.valueOf(2)));
            assertEquals(0, result2.compareTo(BigDecimal.valueOf(5)));
        }

        @Test
        void it_should_apply_rule_with_and_condition_logic() {
            ConditionGroup group = group(List.of(
                    aggregation(LogicalOperator.AND, List.of(
                            condition(ComparisonObjectType.FIRST_OPERAND, ComparisonOperator.EQUALS, BigDecimal.valueOf(5), null),
                            condition(ComparisonObjectType.SECOND_OPERAND, ComparisonOperator.EQUALS, BigDecimal.valueOf(3), null)
                    ))
            ));
            ArithmeticRule rule = rule(group, action(ArithmeticOperation.MULTIPLICATION, ManipulationValueType.RESULT, BigDecimal.valueOf(10)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            BigDecimal result1 = calculationService.calculate(new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3)));
            assertEquals(0, result1.compareTo(BigDecimal.valueOf(80)));

            BigDecimal result2 = calculationService.calculate(new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(2)));
            assertEquals(0, result2.compareTo(BigDecimal.valueOf(7)));
        }

        @Test
        void it_should_apply_rule_with_or_condition_logic() {
            ConditionGroup group = group(List.of(
                    aggregation(LogicalOperator.OR, List.of(
                            condition(ComparisonObjectType.FIRST_OPERAND, ComparisonOperator.EQUALS, BigDecimal.valueOf(5), null),
                            condition(ComparisonObjectType.SECOND_OPERAND, ComparisonOperator.EQUALS, BigDecimal.valueOf(3), null)
                    ))
            ));
            ArithmeticRule rule = rule(group, action(ArithmeticOperation.ADDITION, ManipulationValueType.RESULT, BigDecimal.valueOf(5)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            BigDecimal result1 = calculationService.calculate(new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(2)));
            assertEquals(0, result1.compareTo(BigDecimal.valueOf(12)));

            BigDecimal result2 = calculationService.calculate(new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(2), BigDecimal.valueOf(3)));
            assertEquals(0, result2.compareTo(BigDecimal.valueOf(10)));

            BigDecimal result3 = calculationService.calculate(new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(2), BigDecimal.valueOf(2)));
            assertEquals(0, result3.compareTo(BigDecimal.valueOf(4)));
        }

        @Test
        void it_should_handle_multiple_rules_with_different_conditions() {
            ArithmeticRule rule1 = rule(group(List.of(aggregation(LogicalOperator.AND, List.of(condition(ComparisonObjectType.FIRST_OPERAND, ComparisonOperator.GREATER_THAN, BigDecimal.valueOf(4), null))))), action(ArithmeticOperation.MULTIPLICATION, ManipulationValueType.RESULT, BigDecimal.valueOf(2)));
            ArithmeticRule rule2 = rule(group(List.of(aggregation(LogicalOperator.AND, List.of(condition(ComparisonObjectType.SECOND_OPERAND, ComparisonOperator.LESS_THAN, BigDecimal.valueOf(5), null))))), action(ArithmeticOperation.ADDITION, ManipulationValueType.RESULT, BigDecimal.valueOf(10)));

            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule1, rule2));

            BigDecimal result = calculationService.calculate(new CalculationContext(ArithmeticOperation.MULTIPLICATION, BigDecimal.valueOf(5), BigDecimal.valueOf(2)));
            assertEquals(0, result.compareTo(BigDecimal.valueOf(30)));
        }

        @Test
        void it_should_apply_rule_with_multiple_aggregations_and_mixed_logical_types_in_or_group() {
            ConditionAggregation andAggregation = aggregation(LogicalOperator.AND, List.of(
                    condition(ComparisonObjectType.FIRST_OPERAND, ComparisonOperator.EQUALS, BigDecimal.valueOf(5), null),
                    condition(ComparisonObjectType.SECOND_OPERAND, ComparisonOperator.EQUALS, BigDecimal.valueOf(2), null)
            ));

            ConditionAggregation orAggregation = aggregation(LogicalOperator.OR, List.of(
                    condition(ComparisonObjectType.SECOND_OPERAND, ComparisonOperator.EQUALS, BigDecimal.valueOf(3), null),
                    condition(ComparisonObjectType.FIRST_OPERAND, ComparisonOperator.EQUALS, BigDecimal.valueOf(9), null)
            ));

            ConditionGroup group = new ConditionGroup();
            group.setLogicalOperator(LogicalOperator.OR);
            group.setConditionAggregations(List.of(andAggregation, orAggregation));

            ArithmeticRule rule = rule(group, action(ArithmeticOperation.ADDITION, ManipulationValueType.RESULT, BigDecimal.valueOf(5)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            BigDecimal result = calculationService.calculate(new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3)));
            assertEquals(0, result.compareTo(BigDecimal.valueOf(13)));
        }

        @Test
        void it_should_not_apply_rule_with_multiple_aggregations_and_mixed_logical_types_in_and_group() {
            ConditionAggregation andAggregation = aggregation(LogicalOperator.AND, List.of(
                    condition(ComparisonObjectType.FIRST_OPERAND, ComparisonOperator.EQUALS, BigDecimal.valueOf(5), null),
                    condition(ComparisonObjectType.SECOND_OPERAND, ComparisonOperator.EQUALS, BigDecimal.valueOf(3), null)
            ));

            ConditionAggregation orAggregation = aggregation(LogicalOperator.OR, List.of(
                    condition(ComparisonObjectType.FIRST_OPERAND, ComparisonOperator.EQUALS, BigDecimal.valueOf(9), null),
                    condition(ComparisonObjectType.SECOND_OPERAND, ComparisonOperator.EQUALS, BigDecimal.valueOf(7), null)
            ));

            ConditionGroup group = new ConditionGroup();
            group.setLogicalOperator(LogicalOperator.AND);
            group.setConditionAggregations(List.of(andAggregation, orAggregation));

            ArithmeticRule rule = rule(group, action(ArithmeticOperation.ADDITION, ManipulationValueType.RESULT, BigDecimal.valueOf(5)));
            when(arithmeticRuleRepository.findAll()).thenReturn(List.of(rule));

            BigDecimal result = calculationService.calculate(new CalculationContext(ArithmeticOperation.ADDITION, BigDecimal.valueOf(5), BigDecimal.valueOf(3)));
            assertEquals(0, result.compareTo(BigDecimal.valueOf(8)));
        }
    }

    private Action action(ArithmeticOperation arithmeticOperation, ManipulationValueType manipulationValueType, BigDecimal manipulationValue) {
        Action action = new Action();
        action.setArithmeticOperation(arithmeticOperation);
        action.setManipulationValueType(manipulationValueType);
        action.setManipulationValue(manipulationValue);
        return action;
    }

    private ArithmeticRule rule(Action action) {
        ArithmeticRule rule = new ArithmeticRule();
        rule.setAction(action);
        return rule;
    }

    private ArithmeticRule rule(ConditionGroup group, Action action) {
        ArithmeticRule rule = rule(action);
        rule.setConditionGroup(group);
        return rule;
    }

    private Condition condition(ComparisonObjectType comparisonObjectType, ComparisonOperator comparisonOperator, BigDecimal comparisonValue, ArithmeticOperation comparisonArithmeticOperation) {
        Condition condition = new Condition();
        condition.setComparisonObjectType(comparisonObjectType);
        condition.setComparisonOperator(comparisonOperator);
        condition.setComparisonValue(comparisonValue);
        condition.setComparisonArithmeticOperation(comparisonArithmeticOperation);
        return condition;
    }

    private ConditionAggregation aggregation(LogicalOperator logicalOperator, List<Condition> conditions) {
        ConditionAggregation aggregation = new ConditionAggregation();
        aggregation.setLogicalOperator(logicalOperator);
        aggregation.setConditions(conditions);
        return aggregation;
    }

    private ConditionGroup group(List<ConditionAggregation> aggregations) {
        ConditionGroup group = new ConditionGroup();
        group.setLogicalOperator(LogicalOperator.AND);
        group.setConditionAggregations(aggregations);
        return group;
    }
}

