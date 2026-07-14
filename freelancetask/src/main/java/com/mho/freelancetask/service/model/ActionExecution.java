package com.mho.freelancetask.service.model;

import com.mho.freelancetask.repository.model.ArithmeticOperation;
import com.mho.freelancetask.repository.model.ManipulationValueType;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@Getter
public class ActionExecution {

    private ArithmeticOperation arithmeticOperation;

    private ManipulationValueType manipulationValueType;

    private List<BigDecimal> manipulationValue;
}
