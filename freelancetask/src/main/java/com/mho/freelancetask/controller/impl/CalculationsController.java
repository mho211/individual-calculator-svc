package com.mho.freelancetask.controller.impl;

import com.mho.freelancetask.component.RequestValidator;
import com.mho.freelancetask.controller.ICalculationsOAS;
import com.mho.freelancetask.controller.dto.CalculationDTO;
import com.mho.freelancetask.repository.model.ArithmeticOperation;
import com.mho.freelancetask.repository.model.CalculationContext;
import com.mho.freelancetask.service.CalculationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class CalculationsController implements ICalculationsOAS {

    @Autowired
    private CalculationService calculationService;

    @Autowired
    private RequestValidator requestValidator;

    @Override
    public ResponseEntity<CalculationDTO> createAddition(BigDecimal firstOperand, BigDecimal secondOperand) {
        CalculationContext calculationContext = new CalculationContext(ArithmeticOperation.ADDITION, firstOperand, secondOperand);
        BigDecimal result = calculationService.calculate(calculationContext);

        return ResponseEntity.ok(createResponseObject(firstOperand, secondOperand, result, ArithmeticOperation.ADDITION));
    }

    @Override
    public ResponseEntity<CalculationDTO> createSubtraction(BigDecimal firstOperand, BigDecimal secondOperand) {
        CalculationContext calculationContext = new CalculationContext(ArithmeticOperation.SUBTRACTION, firstOperand, secondOperand);
        BigDecimal result = calculationService.calculate(calculationContext);

        return ResponseEntity.ok(createResponseObject(firstOperand, secondOperand, result, ArithmeticOperation.SUBTRACTION));
    }

    @Override
    public ResponseEntity<CalculationDTO> createMultiplication(BigDecimal firstOperand, BigDecimal secondOperand) {
        CalculationContext calculationContext = new CalculationContext(ArithmeticOperation.MULTIPLICATION, firstOperand, secondOperand);
        BigDecimal result = calculationService.calculate(calculationContext);

        return ResponseEntity.ok(createResponseObject(firstOperand, secondOperand, result, ArithmeticOperation.MULTIPLICATION));
    }

    @Override
    public ResponseEntity<CalculationDTO> createDivision(BigDecimal firstOperand, BigDecimal secondOperand) {
        requestValidator.validateDivisor(secondOperand);

        CalculationContext calculationContext = new CalculationContext(ArithmeticOperation.DIVISION, firstOperand, secondOperand);
        BigDecimal result = calculationService.calculate(calculationContext);

        return ResponseEntity.ok(createResponseObject(firstOperand, secondOperand, result, ArithmeticOperation.DIVISION));
    }

    private CalculationDTO createResponseObject(BigDecimal firstOperand, BigDecimal secondOperandBigDecimal,
                                                BigDecimal result, ArithmeticOperation arithmeticOperation) {
        return new CalculationDTO(firstOperand, secondOperandBigDecimal, arithmeticOperation, result);
    }
}
