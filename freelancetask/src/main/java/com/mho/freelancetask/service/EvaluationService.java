package com.mho.freelancetask.service;

import com.mho.freelancetask.repository.model.ArithmeticRule;
import com.mho.freelancetask.repository.model.CalculationContext;

/**
 * Service to provide functions for evaluation on arithmetic rules
 */
public interface EvaluationService {

    /**
     * calculates if a given arithmetic rule should be applied to a given calculation context.
     * @param calculationContext the calculation context to be evaluated
     * @param arithmeticRule the arithmetic rule to be evaluated
     * @return true if the rule should be applied, false otherwise
     */
    boolean hasRuleToBeApplied(CalculationContext calculationContext, ArithmeticRule arithmeticRule);
}
