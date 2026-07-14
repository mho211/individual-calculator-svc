package com.mho.freelancetask.controller.impl;

import com.mho.freelancetask.component.RequestValidator;
import com.mho.freelancetask.service.CalculationService;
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

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(SpringExtension.class)
@WebAppConfiguration
@ContextConfiguration(classes = CalculationsControllerTest.TestConfig.class)
class CalculationsControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private CalculationService calculationService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        Mockito.reset(calculationService);
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    void it_should_create_addition_and_return_calculation_response() throws Exception {
        when(calculationService.calculate(any())).thenReturn(BigDecimal.valueOf(5));

        mockMvc.perform(post("/v1/calculations/additions")
                        .param("firstOperand", "3")
                        .param("secondOperand", "2")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstOperand").value(3))
                .andExpect(jsonPath("$.secondOperand").value(2))
                .andExpect(jsonPath("$.arithmeticOperation").value("ADDITION"))
                .andExpect(jsonPath("$.result").value(5));
    }

    @Test
    void it_should_create_subtraction_and_return_calculation_response() throws Exception {
        when(calculationService.calculate(any())).thenReturn(BigDecimal.valueOf(1));

        mockMvc.perform(post("/v1/calculations/subtractions")
                        .param("firstOperand", "3")
                        .param("secondOperand", "2")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.arithmeticOperation").value("SUBTRACTION"))
                .andExpect(jsonPath("$.result").value(1));
    }

    @Test
    void it_should_create_multiplication_and_return_calculation_response() throws Exception {
        when(calculationService.calculate(any())).thenReturn(BigDecimal.valueOf(6));

        mockMvc.perform(post("/v1/calculations/multiplications")
                        .param("firstOperand", "3")
                        .param("secondOperand", "2")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.arithmeticOperation").value("MULTIPLICATION"))
                .andExpect(jsonPath("$.result").value(6));
    }

    @Test
    void it_should_create_division_and_return_calculation_response() throws Exception {
        when(calculationService.calculate(any())).thenReturn(BigDecimal.valueOf(1.5));

        mockMvc.perform(post("/v1/calculations/divisions")
                        .param("firstOperand", "3")
                        .param("secondOperand", "2")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.arithmeticOperation").value("DIVISION"))
                .andExpect(jsonPath("$.result").value(1.5));
    }

    @Test
    void it_should_return_bad_request_when_division_by_zero_occurs() throws Exception {
        mockMvc.perform(post("/v1/calculations/divisions")
                        .param("firstOperand", "3")
                        .param("secondOperand", "0")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Divisor cannot be zero"));

        verifyNoInteractions(calculationService);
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

        @Bean
        ControllerExceptionHandler controllerExceptionHandler() {
            return new ControllerExceptionHandler();
        }
    }
}

