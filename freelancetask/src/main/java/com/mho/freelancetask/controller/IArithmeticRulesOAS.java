package com.mho.freelancetask.controller;

import com.mho.freelancetask.controller.dto.ArithmeticRuleDTO;
import com.mho.freelancetask.controller.dto.ArithmeticRulePatchDTO;
import com.mho.freelancetask.controller.dto.ArithmeticRuleRequestBodyDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@Tag(name = "arithmetic-rules", description = "Arithmetic Rules API")
@RequestMapping(IArithmeticRulesOAS.VERSION)
public interface IArithmeticRulesOAS {

    String VERSION = "v1";

    /**
     * Creates an arithmetic rule.
     * @param arithmeticRuleRequestBodyDTO the arithmetic rule to create
     * @return the created arithmetic rule
     */
    @Operation(summary = "Create an arithmetic rule", description = "Creates a new arithmetic rule")
    @ApiResponses(value = {@ApiResponse(responseCode = "201", description = "Successfully created arithmetic rule",
            content = @Content(schema = @Schema(implementation = ArithmeticRuleDTO.class)))})
    @PostMapping(value = "/arithmetic-rules", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ArithmeticRuleDTO> createArithmeticRule(
            @Parameter(description = "The arithmetic rule payload to create", required = true)
            @Valid @RequestBody ArithmeticRuleRequestBodyDTO arithmeticRuleRequestBodyDTO);

    /**
     * Gets an arithmetic rule by its id.
     * @param arithmeticRuleId the identifier of ArithmeticRule
     * @return the ArithmeticRule
     */
    @Operation(summary = "Get an arithmetic rule by ID", description = "Retrieve an arithmetic rule by its unique identifier")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved the arithmetic rule",
            content = @Content(schema = @Schema(implementation = ArithmeticRuleDTO.class))),
            @ApiResponse(responseCode = "404", description = "Arithmetic rule not found")
    })
    @GetMapping(value = "/arithmetic-rules/{arithmeticRuleId}", produces = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ArithmeticRuleDTO> getArithmeticRuleById(
            @Parameter(description = "The ID of the arithmetic rule to retrieve", required = true)
            @PathVariable("arithmeticRuleId") UUID arithmeticRuleId);

    /**
     * Updates an existing arithmetic rule.
     * @param arithmeticRuleId the identifier of the ArithmeticRule to update
     * @param arithmeticRuleRequestBodyDTO the updated arithmetic rule data
     * @return the updated ArithmeticRule
     */
    @Operation(summary = "Update an arithmetic rule", description = "Updates an existing arithmetic rule by its unique identifier")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully updated the arithmetic rule",
                    content = @Content(schema = @Schema(implementation = ArithmeticRuleDTO.class))),
            @ApiResponse(responseCode = "404", description = "Arithmetic rule not found")
    })
    @PutMapping(value = "/arithmetic-rules/{arithmeticRuleId}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ArithmeticRuleDTO> updateArithmeticRule(
            @Parameter(description = "The ID of the arithmetic rule to update", required = true)
            @PathVariable("arithmeticRuleId") UUID arithmeticRuleId,
            @Parameter(description = "The arithmetic rule payload to fully replace mutable fields", required = true)
            @Valid @RequestBody ArithmeticRuleRequestBodyDTO arithmeticRuleRequestBodyDTO);

    /**
     * Partially updates an existing arithmetic rule.
     * Only non-null fields in the patch DTO are applied.
     * @param arithmeticRuleId the identifier of the ArithmeticRule to patch
     * @param arithmeticRulePatchDTO the partial update data
     * @return the patched ArithmeticRule
     */
    @Operation(summary = "Partially update an arithmetic rule", description = "Applies partial updates to an existing arithmetic rule — only provided fields are changed")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully patched the arithmetic rule",
                    content = @Content(schema = @Schema(implementation = ArithmeticRuleDTO.class))),
            @ApiResponse(responseCode = "404", description = "Arithmetic rule not found")
    })
    @PatchMapping(value = "/arithmetic-rules/{arithmeticRuleId}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<ArithmeticRuleDTO> patchArithmeticRule(
            @Parameter(description = "The ID of the arithmetic rule to patch", required = true)
            @PathVariable("arithmeticRuleId") UUID arithmeticRuleId,
            @Parameter(description = "The arithmetic rule payload containing only fields to update", required = true)
            @Valid @RequestBody ArithmeticRulePatchDTO arithmeticRulePatchDTO);

    /**
     * Deletes an arithmetic rule by its id.
     * @param arithmeticRuleId the identifier of ArithmeticRule to delete
     * @return empty response with appropriate status
     */
    @Operation(summary = "Delete an arithmetic rule", description = "Deletes an arithmetic rule by its unique identifier")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Successfully deleted the arithmetic rule"),
            @ApiResponse(responseCode = "404", description = "Arithmetic rule not found")
    })
    @DeleteMapping(value = "/arithmetic-rules/{arithmeticRuleId}")
    ResponseEntity<Void> deleteArithmeticRule(
            @Parameter(description = "The ID of the arithmetic rule to delete", required = true)
            @PathVariable("arithmeticRuleId") UUID arithmeticRuleId);


}
