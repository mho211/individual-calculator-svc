package com.mho.freelancetask.controller.dto;

import com.mho.freelancetask.repository.model.ArithmeticOperation;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
public class CalculationDTO {

    private BigDecimal firstOperand;

    private BigDecimal secondOperand;

    private ArithmeticOperation arithmeticOperation;

    private BigDecimal result;
}
