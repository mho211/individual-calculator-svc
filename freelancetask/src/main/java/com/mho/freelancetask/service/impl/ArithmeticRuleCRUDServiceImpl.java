package com.mho.freelancetask.service.impl;

import com.mho.freelancetask.repository.model.ArithmeticRule;
import com.mho.freelancetask.repository.ArithmeticRuleRepository;
import com.mho.freelancetask.service.ArithmeticRuleCRUDService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ArithmeticRuleCRUDServiceImpl implements ArithmeticRuleCRUDService {

    @Autowired
    private ArithmeticRuleRepository arithmeticRuleRepository;

    @Override
    public ArithmeticRule createArithmeticRule(ArithmeticRule arithmeticRule) {
        return arithmeticRuleRepository.save(arithmeticRule);
    }

    @Override
    public ArithmeticRule readArithmeticRuleById(UUID id) {
        return arithmeticRuleRepository.findById(id).orElse(null);
    }

    @Override
    public ArithmeticRule updateArithmeticRule(ArithmeticRule arithmeticRule) {
        return arithmeticRuleRepository.save(arithmeticRule);
    }

    @Override
    public void deleteArithmeticRuleById(UUID id) {
        arithmeticRuleRepository.deleteById(id);
    }
}
