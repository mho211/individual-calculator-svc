package com.mho.freelancetask.service.impl;

import com.mho.freelancetask.repository.ArithmeticRuleRepository;
import com.mho.freelancetask.repository.model.*;
import com.mho.freelancetask.service.CalculationService;
import com.mho.freelancetask.service.EvaluationService;
import com.mho.freelancetask.service.model.ActionExecution;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CalculationServiceImpl implements CalculationService {

    @Autowired
    private EvaluationService evaluationService;

    @Autowired
    private ArithmeticRuleRepository arithmeticRuleRepository;


    @Override
    public BigDecimal calculate(CalculationContext calculationContext) {
        List<ArithmeticRule> arithmeticRules = arithmeticRuleRepository.findAll();

        List<Action> actionsToBeApplied = arithmeticRules //
                .stream() //
                .filter(rule -> evaluationService.hasRuleToBeApplied(calculationContext, rule)) //
                .map(ArithmeticRule::getAction) //
                .sorted(Comparator.comparingInt(action -> action.getArithmeticOperation().getPriority())) //
                .toList();

        if (actionsToBeApplied.isEmpty()) {
            return calculateWithoutAnyRule(calculationContext);
        } else {
            return execute(calculationContext, actionsToBeApplied);
        }
    }

    private BigDecimal calculateWithoutAnyRule(CalculationContext calculationContext) {
        return switch (calculationContext.getArithmeticOperation()) {
            case ADDITION -> add(calculationContext.getFirstOperand(), calculationContext.getSecondOperand());
            case SUBTRACTION -> subtract(calculationContext.getFirstOperand(), calculationContext.getSecondOperand());
            case MULTIPLICATION -> multiply(calculationContext.getFirstOperand(), calculationContext.getSecondOperand());
            case DIVISION -> divide(calculationContext.getFirstOperand(), calculationContext.getSecondOperand());
            default ->
                    throw new IllegalArgumentException("Unsupported arithmetic operation: " + calculationContext.getArithmeticOperation());
        };
    }

    private BigDecimal execute(CalculationContext calculationContext, List<Action> actions) {
        List<ActionExecution> actionExecutions = actions //
                .stream() //
                .collect(Collectors.groupingBy( //
                        action -> Map.entry(action.getArithmeticOperation(), //
                        action.getManipulationValueType()), Collectors.mapping(Action::getManipulationValue, Collectors.toList())) //
                ).entrySet() //
                .stream() //
                .map(entry -> new ActionExecution(entry.getKey().getKey(), entry.getKey().getValue(), entry.getValue())) //
                .sorted(Comparator.comparingInt(actionExecution -> actionExecution.getArithmeticOperation().getPriority())) //
                .toList();

        BigDecimal firstOperand = applyActionsToOperand(calculationContext.getFirstOperand(), actionExecutions, ManipulationValueType.FIRST_OPERAND);
        BigDecimal secondOperand = applyActionsToOperand(calculationContext.getSecondOperand(), actionExecutions, ManipulationValueType.SECOND_OPERAND);

        BigDecimal result = switch (calculationContext.getArithmeticOperation()) {
            case ADDITION -> add(firstOperand, secondOperand);
            case SUBTRACTION -> subtract(firstOperand, secondOperand);
            case MULTIPLICATION -> multiply(firstOperand, secondOperand);
            case DIVISION -> divide(firstOperand, secondOperand);
            default -> throw new IllegalArgumentException("Unsupported arithmetic operation: " + calculationContext.getArithmeticOperation());
        };

        result = applyActionsToOperand(result, actionExecutions, ManipulationValueType.RESULT);
        return result;
    }

    private BigDecimal applyActionsToOperand(BigDecimal operand, List<ActionExecution> actionExecutions, ManipulationValueType manipulationType) {
        // Apply in this order: MULTIPLICATION -> DIVISION -> ADDITION -> SUBTRACTION
        List<ArithmeticOperation> operationOrder = List.of(
                ArithmeticOperation.MULTIPLICATION,
                ArithmeticOperation.DIVISION,
                ArithmeticOperation.ADDITION,
                ArithmeticOperation.SUBTRACTION
        );

        for (ArithmeticOperation operation : operationOrder) {
            List<BigDecimal> values = actionExecutions
                    .stream()
                    .filter(actionExecution -> actionExecution.getManipulationValueType() == manipulationType)
                    .filter(actionExecution -> actionExecution.getArithmeticOperation() == operation)
                    .map(ActionExecution::getManipulationValue)
                    .flatMap(List::stream)
                    .toList();

            if (values.isEmpty()) {
                continue; // nothing to apply for this operation
            }

            switch (operation) {
                case MULTIPLICATION -> {
                    BigDecimal multiplier = values.stream().reduce(BigDecimal.ONE, this::multiply);
                    operand = multiply(operand, multiplier);
                }
                case DIVISION -> {
                    BigDecimal divisor = values.stream().reduce(BigDecimal.ONE, this::multiply);
                    if (divisor.equals(BigDecimal.ZERO)) {
                        throw new IllegalArgumentException("Cannot divide by zero");
                    }
                    operand = divide(operand, divisor);
                }
                case ADDITION -> {
                    BigDecimal summand = values.stream().reduce(BigDecimal.ZERO, this::add);
                    operand = add(operand, summand);
                }
                case SUBTRACTION -> {
                    BigDecimal subtrahend = values.stream().reduce(BigDecimal.ZERO, this::add);
                    operand = subtract(operand, subtrahend);
                }
            }
        }

        return operand;
    }

    private BigDecimal add(BigDecimal a, BigDecimal b) {
        return a.add(b);
    }

    private BigDecimal subtract(BigDecimal a, BigDecimal b) {
        return a.subtract(b);
    }

    private BigDecimal multiply(BigDecimal a, BigDecimal b) {
        return a.multiply(b);
    }

    private BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.equals(BigDecimal.ZERO)) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a.divide(b);
    }
}
