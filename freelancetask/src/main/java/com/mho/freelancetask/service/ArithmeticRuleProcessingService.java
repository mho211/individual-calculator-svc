package com.mho.freelancetask.service;

import com.mho.freelancetask.controller.dto.ArithmeticRuleDTO;
import com.mho.freelancetask.controller.dto.ArithmeticRulePatchDTO;
import com.mho.freelancetask.controller.dto.ArithmeticRuleRequestBodyDTO;

import java.util.UUID;

/**
 * Provides function to convert and validate requests before processing internal business logic for arithmetic rule CRUD operations.
 */
public interface ArithmeticRuleProcessingService {

    /**
     * Prepares requestBody for internal creation
     * @param arithmeticRuleRequestBodyDTO the request body to be processed
     * @return the result of processed request
     */
    ArithmeticRuleDTO processArithmeticRuleCreation(ArithmeticRuleRequestBodyDTO arithmeticRuleRequestBodyDTO);

    /**
     * Prepares requestBody for internal read
     * @param arithmeticRuleId the ID of the arithmetic rule to be read
     * @return the result of processed request
     */
    ArithmeticRuleDTO processArithmeticRuleRequest(UUID arithmeticRuleId);

    /**
     * Prepares requestBody for internal update
     * @param arithmeticRuleId the ID of the arithmetic rule to be updated
     * @param arithmeticRuleRequestBodyDTO the request body to be processed
     * @return the result of processed request
     */
    ArithmeticRuleDTO processArithmeticRuleUpdate(UUID arithmeticRuleId, ArithmeticRuleRequestBodyDTO arithmeticRuleRequestBodyDTO);

    /**
     * Prepares requestBody for internal patch
     * @param arithmeticRuleId the ID of the arithmetic rule to be patched
     * @param arithmeticRulePatchDTO the request body to be processed
     * @return the result of processed request
     */
    ArithmeticRuleDTO processArithmeticRulePatch(UUID arithmeticRuleId, ArithmeticRulePatchDTO arithmeticRulePatchDTO);

    /**
     * Prepares request for internal deletion
     * @param arithmeticRuleId the ID of the arithmetic rule to be deleted
     */
    void processArithmeticRuleDelete(UUID arithmeticRuleId);
}
