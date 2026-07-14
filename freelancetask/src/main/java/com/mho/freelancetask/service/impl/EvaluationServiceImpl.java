package com.mho.freelancetask.service.impl;

import com.mho.freelancetask.repository.model.*;
import com.mho.freelancetask.service.EvaluationService;
import org.springframework.stereotype.Service;

@Service
public class EvaluationServiceImpl implements EvaluationService {

    @Override
    public boolean hasRuleToBeApplied(CalculationContext calculationContext, ArithmeticRule arithmeticRule) {
        return isConditionGroupMet(calculationContext, arithmeticRule.getConditionGroup());
    }

    private boolean isConditionGroupMet(CalculationContext calculationContext, ConditionGroup conditionGroup) {
        if (conditionGroup == null || conditionGroup.getConditionAggregations() == null) {
            return true; // no conditions means rule always applies
        }
        if (conditionGroup.getLogicalOperator() == LogicalOperator.AND) {
            return conditionGroup.getConditionAggregations() //
                    .stream() //
                    .allMatch(conditionAggregation -> isConditionAggregationMet(calculationContext, conditionAggregation));
        } else if (conditionGroup.getLogicalOperator() == LogicalOperator.OR) {
            return conditionGroup.getConditionAggregations() //
                    .stream() //
                    .anyMatch(conditionAggregation -> isConditionAggregationMet(calculationContext, conditionAggregation));
        }
        return false;
    }

    private boolean isConditionAggregationMet(CalculationContext calculationContext, ConditionAggregation conditionAggregation) {
        if (conditionAggregation == null || conditionAggregation.getConditions() == null) {
            return true; // no conditions means aggregation always applies
        }
        if (conditionAggregation.getLogicalOperator() == LogicalOperator.AND) {
            return conditionAggregation.getConditions() //
                    .stream() //
                    .allMatch(condition -> isConditionMet(calculationContext, condition));
        } else if (conditionAggregation.getLogicalOperator() == LogicalOperator.OR) {
            return conditionAggregation.getConditions() //
                    .stream() //
                    .anyMatch(condition -> isConditionMet(calculationContext, condition));
        }
        return false;
    }

    private boolean isConditionMet(CalculationContext calculationContext, Condition condition) {
        return switch (condition.getComparisonObjectType()) {
            case ARITHMETIC_OPERATION -> evaluateComparison(
                    condition.getComparisonOperator(),
                    condition.getComparisonArithmeticOperation().compareTo(calculationContext.getArithmeticOperation())
            );
            case FIRST_OPERAND -> evaluateComparison(
                    condition.getComparisonOperator(),
                    calculationContext.getFirstOperand().compareTo(condition.getComparisonValue())
            );
            case SECOND_OPERAND -> evaluateComparison(
                    condition.getComparisonOperator(),
                    calculationContext.getSecondOperand().compareTo(condition.getComparisonValue())
            );
            // Result rule has always to be evaluated after calculation
            case RESULT -> true;
            default ->
                    throw new IllegalArgumentException("Unknown ComparisonObjectType: " + condition.getComparisonObjectType());
        };
    }

    private boolean evaluateComparison(ComparisonOperator operator, int comparisonResult) {
        return switch (operator) {
            case EQUALS -> comparisonResult == 0;
            case NOT_EQUALS -> comparisonResult != 0;
            case GREATER_THAN -> comparisonResult > 0;
            case GREATER_OR_EQUALS -> comparisonResult >= 0;
            case LESS_THAN -> comparisonResult < 0;
            case LESS_OR_EQUALS -> comparisonResult <= 0;
            default -> throw new IllegalArgumentException("Unknown ComparisonOperator: " + operator);
        };
    }

}
