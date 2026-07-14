package com.mho.freelancetask.component;

import com.mho.freelancetask.repository.model.Action;
import com.mho.freelancetask.repository.model.ArithmeticOperation;
import com.mho.freelancetask.repository.model.ManipulationValueType;
import jakarta.validation.ConstraintViolationException;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * Validates incoming requests
 */
@Component
public class RequestValidator {

    /**
     * Validates request on division by zero.
     * @param secondOperand the second operand to validate on zero
     * @throws ArithmeticException if the second operand is zero
     */
    public void validateDivisor(BigDecimal secondOperand) {
        if (secondOperand.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("Divisor cannot be zero");
        }
    }

    /**
     * Validates if action is valid due to not accepted division by zero.
     * @param action the action to validate
     * @throws ConstraintViolationException if the action is null
     * @throws ArithmeticException if the action involves division by zero
     */
    public void validateActionInput(Action action) {
        if (action == null) {
            throw new ConstraintViolationException("Action cannot be null", null);
        }
        if (action.getManipulationValueType() == ManipulationValueType.SECOND_OPERAND //
                && action.getArithmeticOperation() == ArithmeticOperation.DIVISION //
                && action.getManipulationValue() != null //
                && action.getManipulationValue().compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("Divisor cannot be zero");
        }
    }
}
