package com.mho.freelancetask.controller.impl;

import com.mho.freelancetask.controller.dto.ArithmeticRuleDTO;
import com.mho.freelancetask.controller.dto.ArithmeticRulePatchDTO;
import com.mho.freelancetask.controller.dto.ArithmeticRuleRequestBodyDTO;
import com.mho.freelancetask.service.ArithmeticRuleProcessingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@WebAppConfiguration
@ContextConfiguration(classes = ArithmeticRulesControllerTest.TestConfig.class)
class ArithmeticRulesControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private ArithmeticRuleProcessingService arithmeticRuleProcessingService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        Mockito.reset(arithmeticRuleProcessingService);
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    void it_should_create_arithmetic_rule_and_return_response() throws Exception {
        ArithmeticRuleDTO response = new ArithmeticRuleDTO();
        response.setName("Rule A");
        response.setDescription("Rule A description");

        when(arithmeticRuleProcessingService.processArithmeticRuleCreation(any(ArithmeticRuleRequestBodyDTO.class)))
                .thenReturn(response);

        mockMvc.perform(post("/v1/arithmetic-rules")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Rule A",
                                  "description": "Rule A description"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Rule A"))
                .andExpect(jsonPath("$.description").value("Rule A description"));
    }

    @Test
    void it_should_return_arithmetic_rule_by_id() throws Exception {
        UUID ruleId = UUID.randomUUID();
        ArithmeticRuleDTO response = new ArithmeticRuleDTO();
        response.setName("Rule B");
        response.setDescription("Rule B description");

        when(arithmeticRuleProcessingService.processArithmeticRuleRequest(eq(ruleId))).thenReturn(response);

        mockMvc.perform(get("/v1/arithmetic-rules/{arithmeticRuleId}", ruleId)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Rule B"));
    }

    @Test
    void it_should_return_not_found_when_rule_does_not_exist() throws Exception {
        UUID ruleId = UUID.randomUUID();
        when(arithmeticRuleProcessingService.processArithmeticRuleRequest(eq(ruleId))).thenReturn(null);

        mockMvc.perform(get("/v1/arithmetic-rules/{arithmeticRuleId}", ruleId)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void it_should_update_arithmetic_rule_and_return_response() throws Exception {
        UUID ruleId = UUID.randomUUID();
        ArithmeticRuleDTO response = new ArithmeticRuleDTO();
        response.setName("Updated Rule");

        when(arithmeticRuleProcessingService.processArithmeticRuleUpdate(eq(ruleId), any(ArithmeticRuleRequestBodyDTO.class)))
                .thenReturn(response);

        mockMvc.perform(put("/v1/arithmetic-rules/{arithmeticRuleId}", ruleId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Updated Rule"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Rule"));
    }

    @Test
    void it_should_return_not_found_when_updating_unknown_rule() throws Exception {
        UUID ruleId = UUID.randomUUID();

        when(arithmeticRuleProcessingService.processArithmeticRuleUpdate(eq(ruleId), any(ArithmeticRuleRequestBodyDTO.class)))
                .thenReturn(null);

        mockMvc.perform(put("/v1/arithmetic-rules/{arithmeticRuleId}", ruleId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Updated Rule"
                                }
                                """))
                .andExpect(status().isNotFound());
    }

    @Test
    void it_should_patch_arithmetic_rule_and_return_response() throws Exception {
        UUID ruleId = UUID.randomUUID();
        ArithmeticRuleDTO response = new ArithmeticRuleDTO();
        response.setDescription("Patched Description");

        when(arithmeticRuleProcessingService.processArithmeticRulePatch(eq(ruleId), any(ArithmeticRulePatchDTO.class)))
                .thenReturn(response);

        mockMvc.perform(patch("/v1/arithmetic-rules/{arithmeticRuleId}", ruleId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "description": "Patched Description"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Patched Description"));
    }

    @Test
    void it_should_delete_arithmetic_rule_and_return_no_content() throws Exception {
        UUID ruleId = UUID.randomUUID();

        mockMvc.perform(delete("/v1/arithmetic-rules/{arithmeticRuleId}", ruleId))
                .andExpect(status().isNoContent());

        verify(arithmeticRuleProcessingService).processArithmeticRuleDelete(eq(ruleId));
    }

    @Configuration
    @EnableWebMvc
    static class TestConfig {

        @Bean
        ArithmeticRuleProcessingService arithmeticRuleProcessingService() {
            return Mockito.mock(ArithmeticRuleProcessingService.class);
        }

        @Bean
        ArithmeticRulesController arithmeticRulesController() {
            return new ArithmeticRulesController();
        }

        @Bean
        ControllerExceptionHandler controllerExceptionHandler() {
            return new ControllerExceptionHandler();
        }
    }
}

