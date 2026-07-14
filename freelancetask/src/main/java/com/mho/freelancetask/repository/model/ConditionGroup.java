package com.mho.freelancetask.repository.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

/**
 * A condition group consists of any number of condition aggregations and a logical operator that defines how these aggregations are combined.
 * Each condition aggregation can contain any number of conditions.
 * And the logical operator specifies whether the conditions should be evaluated using AND or OR logic.
 */
@Entity
@Getter
@Setter
public class ConditionGroup {

    @Id
    @GeneratedValue
    @Column(name = "ID", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "LOGICAL_OPERATOR", nullable = false)
    @Enumerated(EnumType.STRING)
    private LogicalOperator logicalOperator;

    @OneToMany(mappedBy = "conditionGroup", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ConditionAggregation> conditionAggregations;
}
