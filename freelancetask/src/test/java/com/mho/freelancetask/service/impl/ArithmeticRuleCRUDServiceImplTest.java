package com.mho.freelancetask.service.impl;

import com.mho.freelancetask.repository.model.ArithmeticRule;
import com.mho.freelancetask.repository.ArithmeticRuleRepository;
import com.mho.freelancetask.service.ArithmeticRuleCRUDService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.UUID;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = ArithmeticRuleCRUDServiceImpl.class)
public class ArithmeticRuleCRUDServiceImplTest {

    @Autowired
    private ArithmeticRuleCRUDService arithmeticRuleCRUDService;

    @MockitoBean
    private ArithmeticRuleRepository arithmeticRuleRepository;

    @MockitoBean
    private ArithmeticRule arithmeticRule;

    @Test
    public void it_should_call_repository_save_method() {
        arithmeticRuleCRUDService.createArithmeticRule(arithmeticRule);
        verify(arithmeticRuleRepository, times(1)).save(arithmeticRule);
    }

    @Test
    public void it_should_call_repository_read_method() {
        UUID id = UUID.randomUUID();
        arithmeticRuleCRUDService.readArithmeticRuleById(id);
        verify(arithmeticRuleRepository, times(1)).findById(id);
    }

    @Test
    public void it_should_call_repository_update_method() {
        arithmeticRuleCRUDService.updateArithmeticRule(arithmeticRule);
        verify(arithmeticRuleRepository, times(1)).save(arithmeticRule);
    }

    @Test
    public void it_should_call_repository_delete_method() {
        UUID id = UUID.randomUUID();
        arithmeticRuleCRUDService.deleteArithmeticRuleById(id);
        verify(arithmeticRuleRepository, times(1)).deleteById(id);
    }
}
