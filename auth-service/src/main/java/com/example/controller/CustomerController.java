package com.example.controller;


import com.example.dto.request_dto.RegisterCustomerRequestDTO;
import com.example.dto.request_dto.UpdateCustomerProfileRequestDTO;
import com.example.dto.response_dto.RegisterCustomerResponseDTO;
import com.example.dto.response_dto.UpdateCustomerProfileResponseDTO;
import com.example.dto.response_dto.UserResponseDTO;
import com.example.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/customers")
@Tag(name = "Customer", description = "Endpoints for customer registration and updates")
public class CustomerController {

    private final CustomerService customerService;

    @PreAuthorize("hasRole('ADMIN') && hasAuthority('CREATE')")
    @Operation(summary = "Create customer")
    @ApiResponses(value = {@ApiResponse(responseCode = "201", description = "Customer registered successfully",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = RegisterCustomerResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input", content = @Content)})
    @PostMapping("/")
    public ResponseEntity<RegisterCustomerResponseDTO> createCustomer(@Valid @RequestBody RegisterCustomerRequestDTO registerCustomerRequestDTO) {

        return ResponseEntity.status(201).body(customerService.create(registerCustomerRequestDTO));
    }

    @PreAuthorize("hasRole('ADMIN') && hasAuthority('DELETE')")
    @Operation(summary = "Remove customer (cautious, removed customers can not be recovered)")
    @ApiResponses(value = {@ApiResponse(responseCode = "204", description = "Customer removed",
            content = @Content), @ApiResponse(responseCode = "400", description = "Invalid input", content = @Content)})
    @DeleteMapping("/{customerId}/remove")
    public ResponseEntity<Void> removeCustomer(@PathVariable UUID customerId, HttpServletRequest request) {
        customerService.removeCustomer(customerId, request);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Update customer profile")
    @ApiResponses(value = {@ApiResponse(responseCode = "200", description = "Customer updated successfully",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input", content = @Content)})
    @PreAuthorize("hasAuthority('UPDATE')")
    @PutMapping("/update")
    public ResponseEntity<UpdateCustomerProfileResponseDTO> updateProfile(
            @Valid @RequestBody UpdateCustomerProfileRequestDTO updateUserProfileRequestDTO,
            Authentication authentication
    ) {
        return ResponseEntity.ok(customerService.updateCustomerProfile(updateUserProfileRequestDTO, authentication));
    }
}
