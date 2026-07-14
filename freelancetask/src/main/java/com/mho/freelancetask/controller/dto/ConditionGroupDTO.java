package com.mho.freelancetask.controller.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.mho.freelancetask.repository.model.LogicalOperator;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConditionGroupDTO {

    @JsonProperty("logicalOperator")
    private LogicalOperator logicalOperator;

    @JsonProperty("conditionAggregations")
    private List<ConditionAggregationDTO> conditionAggregations;
}


