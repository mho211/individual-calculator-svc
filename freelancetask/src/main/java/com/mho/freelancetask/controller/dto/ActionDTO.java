package com.mho.freelancetask.controller.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.mho.freelancetask.repository.model.ArithmeticOperation;
import com.mho.freelancetask.repository.model.ManipulationValueType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ActionDTO {

    @JsonProperty("arithmeticOperation")
    private ArithmeticOperation arithmeticOperation;

    @JsonProperty("manipulationValueType")
    private ManipulationValueType manipulationValueType;

    @JsonProperty("manipulationValue")
    private BigDecimal manipulationValue;
}


