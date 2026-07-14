package com.mho.freelancetask.controller.impl;

import com.mho.freelancetask.controller.IArithmeticRulesOAS;
import com.mho.freelancetask.controller.dto.ArithmeticRulePatchDTO;
import com.mho.freelancetask.controller.dto.ArithmeticRuleDTO;
import com.mho.freelancetask.controller.dto.ArithmeticRuleRequestBodyDTO;
import com.mho.freelancetask.service.ArithmeticRuleProcessingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class ArithmeticRulesController implements IArithmeticRulesOAS {

    @Autowired
    private ArithmeticRuleProcessingService arithmeticRuleProcessingService;


    @Override
    public ResponseEntity<ArithmeticRuleDTO> createArithmeticRule(ArithmeticRuleRequestBodyDTO arithmeticRuleRequestBodyDTO) {
        ArithmeticRuleDTO arithmeticRuleDTO = arithmeticRuleProcessingService.processArithmeticRuleCreation(arithmeticRuleRequestBodyDTO);
        return ResponseEntity.ok(arithmeticRuleDTO);
    }

    @Override
    public ResponseEntity<ArithmeticRuleDTO> getArithmeticRuleById(UUID arithmeticRuleId) {
        ArithmeticRuleDTO arithmeticRuleDTO = arithmeticRuleProcessingService.processArithmeticRuleRequest(arithmeticRuleId);
        if (arithmeticRuleDTO == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(arithmeticRuleDTO);
    }

    @Override
    public ResponseEntity<ArithmeticRuleDTO> updateArithmeticRule(UUID arithmeticRuleId, ArithmeticRuleRequestBodyDTO arithmeticRuleRequestBodyDTO) {
        ArithmeticRuleDTO arithmeticRuleDTO = arithmeticRuleProcessingService.processArithmeticRuleUpdate(arithmeticRuleId, arithmeticRuleRequestBodyDTO);
        if (arithmeticRuleDTO == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(arithmeticRuleDTO);
    }

    @Override
    public ResponseEntity<ArithmeticRuleDTO> patchArithmeticRule(UUID arithmeticRuleId, ArithmeticRulePatchDTO arithmeticRulePatchDTO) {
        ArithmeticRuleDTO arithmeticRuleDTO = arithmeticRuleProcessingService.processArithmeticRulePatch(arithmeticRuleId, arithmeticRulePatchDTO);
        if (arithmeticRuleDTO == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(arithmeticRuleDTO);
    }

    @Override
    public ResponseEntity<Void> deleteArithmeticRule(UUID arithmeticRuleId) {
        arithmeticRuleProcessingService.processArithmeticRuleDelete(arithmeticRuleId);
        return ResponseEntity.noContent().build();
    }
}


