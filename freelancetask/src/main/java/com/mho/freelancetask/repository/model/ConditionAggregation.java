package com.mho.freelancetask.repository.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

/**
 * Represents a logical aggregation of conditions, allowing for complex conditional logic to be defined.
 */
@Entity
@Getter
@Setter
public class ConditionAggregation {

    @Id
    @GeneratedValue
    @Column(name = "ID", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "LOGICAL_OPERATOR", nullable = false)
    @Enumerated(EnumType.STRING)
    private LogicalOperator logicalOperator;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CONDITION_GROUP_ID", nullable = false)
    private ConditionGroup conditionGroup;

    @OneToMany(mappedBy = "conditionAggregation", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Condition> conditions;
}
