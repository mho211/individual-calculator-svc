package com.mho.freelancetask.repository.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@Setter
public class Action {

    @Id
    @GeneratedValue
    private UUID id;

    @NotNull
    private ArithmeticOperation arithmeticOperation;

    @NotNull
    private ManipulationValueType manipulationValueType;

    @NotNull
    private BigDecimal manipulationValue;
}
