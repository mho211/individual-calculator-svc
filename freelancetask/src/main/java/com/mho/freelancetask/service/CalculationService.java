package com.mho.freelancetask.service;

import com.mho.freelancetask.repository.model.CalculationContext;

import java.math.BigDecimal;

/**
 * Service to provide calculation functions
 */
public interface CalculationService {

    /**
     * The function executes calculation by a given calculation context.
     * @param calculationContext the context containing the data for the calculation
     * @return the result of the calculation
     */
    BigDecimal calculate(CalculationContext calculationContext);
}
