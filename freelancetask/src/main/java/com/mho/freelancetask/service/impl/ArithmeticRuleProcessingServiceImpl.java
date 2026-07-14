package com.mho.freelancetask.service.impl;

import com.mho.freelancetask.component.RequestValidator;
import com.mho.freelancetask.controller.dto.ArithmeticRuleDTO;
import com.mho.freelancetask.controller.dto.ArithmeticRulePatchDTO;
import com.mho.freelancetask.controller.dto.ArithmeticRuleRequestBodyDTO;
import com.mho.freelancetask.controller.dto.mapper.ArithmeticRuleMapper;
import com.mho.freelancetask.controller.dto.mapper.ArithmeticRulePatchMapper;
import com.mho.freelancetask.repository.model.ArithmeticRule;
import com.mho.freelancetask.service.ArithmeticRuleCRUDService;
import com.mho.freelancetask.service.ArithmeticRuleProcessingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ArithmeticRuleProcessingServiceImpl implements ArithmeticRuleProcessingService {

    @Autowired
    private ArithmeticRuleMapper arithmeticRuleMapper;

    @Autowired
    private ArithmeticRulePatchMapper arithmeticRulePatchMapper;

    @Autowired
    private ArithmeticRuleCRUDService arithmeticRuleCRUDService;

    @Autowired
    private RequestValidator requestValidator;

    @Override
    public ArithmeticRuleDTO processArithmeticRuleCreation(ArithmeticRuleRequestBodyDTO arithmeticRuleRequestBodyDTO) {
        ArithmeticRule arithmeticRule = arithmeticRuleMapper.toEntityFromRequest(arithmeticRuleRequestBodyDTO);
        requestValidator.validateActionInput(arithmeticRule.getAction());

        ArithmeticRule dbRule = arithmeticRuleCRUDService.createArithmeticRule(arithmeticRule);
        return arithmeticRuleMapper.toResponseDto(dbRule);
    }

    @Override
    public ArithmeticRuleDTO processArithmeticRuleRequest(UUID arithmeticRuleId) {
        ArithmeticRule arithmeticRule = arithmeticRuleCRUDService.readArithmeticRuleById(arithmeticRuleId);
        if (arithmeticRule == null) {
            return null;
        }
        return arithmeticRuleMapper.toResponseDto(arithmeticRule);
    }

    @Override
    public ArithmeticRuleDTO processArithmeticRuleUpdate(UUID arithmeticRuleId, ArithmeticRuleRequestBodyDTO arithmeticRuleRequestBodyDTO) {
        ArithmeticRule existingRule = arithmeticRuleCRUDService.readArithmeticRuleById(arithmeticRuleId);
        if (existingRule == null) {
            return null;
        }

        ArithmeticRule arithmeticRule = arithmeticRuleMapper.toEntityFromRequest(arithmeticRuleRequestBodyDTO);
        // Enforce path id as source of truth for updates.
        arithmeticRule.setId(arithmeticRuleId);
        requestValidator.validateActionInput(arithmeticRule.getAction());

        ArithmeticRule dbRule = arithmeticRuleCRUDService.updateArithmeticRule(arithmeticRule);
        return arithmeticRuleMapper.toResponseDto(dbRule);
    }

    @Override
    public ArithmeticRuleDTO processArithmeticRulePatch(UUID arithmeticRuleId, ArithmeticRulePatchDTO arithmeticRulePatchDTO) {
        ArithmeticRule existingRule = arithmeticRuleCRUDService.readArithmeticRuleById(arithmeticRuleId);
        if (existingRule == null) {
            return null;
        }
        arithmeticRulePatchMapper.patchArithmeticRule(arithmeticRulePatchDTO, existingRule);
        requestValidator.validateActionInput(existingRule.getAction());
        ArithmeticRule updatedRule = arithmeticRuleCRUDService.updateArithmeticRule(existingRule);
        return arithmeticRuleMapper.toResponseDto(updatedRule);
    }

    @Override
    public void processArithmeticRuleDelete(UUID arithmeticRuleId) {
        arithmeticRuleCRUDService.deleteArithmeticRuleById(arithmeticRuleId);
    }
}
