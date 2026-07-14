package com.mho.freelancetask.service;

import com.mho.freelancetask.repository.model.ArithmeticRule;

import java.util.UUID;

/**
 * CRUD service interface for managing ArithmeticRule entities.
 * This interface defines the basic operations for creating, reading, updating, and deleting arithmetic rules.
 */
public interface ArithmeticRuleCRUDService {

    /**
     * create a new arithmetic rule
     * @param arithmeticRule the arithmetic rule to be created
     * @return the created arithmetic rule
     */
    ArithmeticRule createArithmeticRule(ArithmeticRule arithmeticRule);

    /**
     * read an arithmetic rule by its ID
     * @param id the ID of the arithmetic rule
     * @return the arithmetic rule with the specified ID
     */
    ArithmeticRule readArithmeticRuleById(UUID id);

    /**
     * update an existing arithmetic rule
     * @param arithmeticRule the arithmetic rule to be updated
     * @return the updated arithmetic rule
     */
    ArithmeticRule updateArithmeticRule(ArithmeticRule arithmeticRule);

    /**
     * delete an arithmetic rule by its ID
     * @param id the ID of the arithmetic rule to be deleted
     */
    void deleteArithmeticRuleById(UUID id);
}
