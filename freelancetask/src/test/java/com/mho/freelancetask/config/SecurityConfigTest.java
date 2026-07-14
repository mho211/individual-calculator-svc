package com.mho.freelancetask.config;

import com.mho.freelancetask.component.RequestValidator;
import com.mho.freelancetask.controller.impl.CalculationsController;
import com.mho.freelancetask.repository.model.CalculationContext;
import com.mho.freelancetask.service.CalculationService;
import jakarta.servlet.Filter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@WebAppConfiguration
@ContextConfiguration(classes = {SecurityConfig.class, SecurityConfigTest.TestConfig.class})
class SecurityConfigTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    @Qualifier("springSecurityFilterChain")
    private Filter springSecurityFilterChain;

    @Autowired
    private SecurityFilterChain securityFilterChain;

    @Autowired
    private CalculationService calculationService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        Mockito.reset(calculationService);
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext)
                .addFilters(springSecurityFilterChain)
                .build();
    }

    @Test
    void security_filter_chain_is_created() {
        assertNotNull(securityFilterChain);
    }

    @Test
    void security_configuration_allows_access_to_calculation_endpoint() throws Exception {
        when(calculationService.calculate(any(CalculationContext.class))).thenReturn(BigDecimal.valueOf(5));

        mockMvc.perform(post("/v1/calculations/additions")
                        .param("firstOperand", "3")
                        .param("secondOperand", "2")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(5));
    }

    @Configuration
    @EnableWebMvc
    static class TestConfig {

        @Bean
        CalculationService calculationService() {
            return Mockito.mock(CalculationService.class);
        }

        @Bean
        RequestValidator requestValidator() {
            return new RequestValidator();
        }

        @Bean
        CalculationsController calculationsController() {
            return new CalculationsController();
        }
    }
}

