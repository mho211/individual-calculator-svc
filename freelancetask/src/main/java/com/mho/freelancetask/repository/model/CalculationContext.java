package com.mho.freelancetask.repository.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
public class CalculationContext {

    private ArithmeticOperation arithmeticOperation;

    private BigDecimal firstOperand;

    private BigDecimal secondOperand;
}
