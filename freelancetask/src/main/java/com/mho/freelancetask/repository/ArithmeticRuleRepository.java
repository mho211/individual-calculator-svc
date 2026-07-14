package com.mho.freelancetask.repository;

import com.mho.freelancetask.repository.model.ArithmeticRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * Interface to provide database access for ArithmeticRules
 */
public interface ArithmeticRuleRepository extends JpaRepository<ArithmeticRule, UUID> {

}
