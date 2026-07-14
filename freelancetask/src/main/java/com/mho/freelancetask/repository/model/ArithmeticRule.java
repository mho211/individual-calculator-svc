package com.mho.freelancetask.repository.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.util.UUID;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public class ArithmeticRule {

    @Id
    @GeneratedValue
    @Column(name = "ID", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "NAME", updatable = true, nullable = true)
    private String name;

    @Column(name = "DESCRIPTION", updatable = true, nullable = true)
    private String description;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    @JoinColumn(name = "CONDITION_GROUP_ID", nullable = true)
    @NotNull
    private ConditionGroup conditionGroup;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "ACTION_ID", nullable = false)
    @NotNull
    private Action action;

    @CreatedDate
    @Column(name = "CREATED_AT", updatable = false, nullable = false)
    private Instant createdAt;

    @LastModifiedDate
    @Column(name = "UPDATED_AT", updatable = true, nullable = false)
    private Instant updatedAt;

}
