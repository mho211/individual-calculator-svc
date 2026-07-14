package com.mho.freelancetask.controller.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.mho.freelancetask.repository.model.ArithmeticOperation;
import com.mho.freelancetask.repository.model.ComparisonObjectType;
import com.mho.freelancetask.repository.model.ComparisonOperator;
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
public class ConditionDTO {

    @JsonProperty("comparisonObjectType")
    private ComparisonObjectType comparisonObjectType;

    @JsonProperty("comparisonOperator")
    private ComparisonOperator comparisonOperator;

    @JsonProperty("comparisonValue")
    private BigDecimal comparisonValue;

    @JsonProperty("comparisonArithmeticOperation")
    private ArithmeticOperation comparisonArithmeticOperation;
}


