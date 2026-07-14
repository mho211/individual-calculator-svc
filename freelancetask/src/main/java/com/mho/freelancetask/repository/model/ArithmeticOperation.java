package com.mho.freelancetask.repository.model;

import lombok.Getter;

@Getter
public enum ArithmeticOperation {

    ADDITION(2),

    SUBTRACTION(3),

    MULTIPLICATION(1),

    DIVISION(2);

    private final int priority;

    ArithmeticOperation(int priority) {
        this.priority = priority;
    }
}
