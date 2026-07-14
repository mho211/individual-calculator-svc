package com.mho.freelancetask.controller;

import com.mho.freelancetask.controller.dto.CalculationDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@Tag(name = "calculations", description = "Calculator API")
@RequestMapping(ICalculationsOAS.VERSION)
public interface ICalculationsOAS {

    String VERSION = "v1";

    /**
     * Calculates an addition of given operands.
     * @param firstOperand the first operand to be added
     * @param secondOperand the second operand to be added
     * @return the result of the addition
     */
    @Operation(summary = "Calculates an addition.", description = "Calculates an addition.")
    @ApiResponses(value = {@ApiResponse(responseCode = "204", description = "Successfully calculated an addition.",
            content = @Content(schema = @Schema(implementation = CalculationDTO.class)))})
    @PostMapping(value = "/calculations/additions", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<CalculationDTO> createAddition(
            @RequestParam BigDecimal firstOperand,
            @RequestParam BigDecimal secondOperand
    );

    /**
     * Calculates a subtraction of given operands.
     * @param firstOperand the first operand to be subtracted
     * @param secondOperand the second operand to be subtracted
     * @return the result of the subtraction
     */
    @Operation(summary = "Calculates a subtraction.", description = "Calculates a subtraction.")
    @ApiResponses(value = {@ApiResponse(responseCode = "204", description = "Successfully calculated a subtraction.",
            content = @Content(schema = @Schema(implementation = CalculationDTO.class)))})
    @PostMapping(value = "/calculations/subtractions", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<CalculationDTO> createSubtraction(
            @RequestParam BigDecimal firstOperand,
            @RequestParam BigDecimal secondOperand
    );

    /**
     * Calculates a multiplication of given operands.
     * @param firstOperand the first operand to be multiplied
     * @param secondOperand the second operand to be multiplied
     * @return the result of the multiplication
     */
    @Operation(summary = "Calculates a multiplication.", description = "Calculates a multiplication.")
    @ApiResponses(value = {@ApiResponse(responseCode = "204", description = "Successfully calculated a multiplication.",
            content = @Content(schema = @Schema(implementation = CalculationDTO.class)))})
    @PostMapping(value = "/calculations/multiplications", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<CalculationDTO> createMultiplication(
            @RequestParam BigDecimal firstOperand,
            @RequestParam BigDecimal secondOperand
    );

    /**
     * Calculates a division of given operands.
     * @param firstOperand the first operand to be divided
     * @param secondOperand the second operand to be divided
     * @return the result of the division
     */
    @Operation(summary = "Calculates a division.", description = "Calculates a division.")
    @ApiResponses(value = {@ApiResponse(responseCode = "204", description = "Successfully calculated a division.",
            content = @Content(schema = @Schema(implementation = CalculationDTO.class)))})
    @PostMapping(value = "/calculations/divisions", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<CalculationDTO> createDivision(
            @RequestParam BigDecimal firstOperand,
            @RequestParam BigDecimal secondOperand
    );
}
