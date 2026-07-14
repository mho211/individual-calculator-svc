package com.mho.freelancetask.repository.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@Setter
public class Condition {

    @Id
    @GeneratedValue
    @Column(name = "ID", updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CONDITION_AGGREGATION_ID", nullable = false)
    @NotNull
    private ConditionAggregation conditionAggregation;

    @Column(name = "COMPARISON_OBJECT_TYPE", nullable = false)
    @Enumerated(EnumType.STRING)
    @NotNull
    private ComparisonObjectType comparisonObjectType;

    @Column(name = "COMPARISON_OPERATOR", nullable = false)
    @Enumerated(EnumType.STRING)
    @NotNull
    private ComparisonOperator comparisonOperator;

    @Column(name = "COMPARISON_VALUE")
    @NotNull
    private BigDecimal comparisonValue;

    @Column(name = "COMPARISON_ARITHMETIC_OPERATION")
    @Enumerated(EnumType.STRING)
    @NotNull
    private ArithmeticOperation comparisonArithmeticOperation;

}
