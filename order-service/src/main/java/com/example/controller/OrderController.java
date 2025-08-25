package com.example.controller;

import com.example.dto.request_dto.OrderRequestDTO;
import com.example.dto.response_dto.OrderResponseDTO;
import com.example.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
@Tag(name = "Order", description = "Endpoints for managing orders")
public class OrderController {

    private final OrderService orderService;

    @Operation(summary = "Operation for creating a new order")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Order created successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = OrderResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request or product quantity exceeded", content = @Content),
            @ApiResponse(responseCode = "404", description = "Product not found", content = @Content)
    })
    @PreAuthorize("hasAnyAuthority('CREATE', 'CREATE_ORDER')")
    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<OrderResponseDTO> createOrder(
            @Valid @RequestBody OrderRequestDTO orderRequestDTO,
            HttpServletRequest request,
            Authentication connectedUser) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createAnOrder(orderRequestDTO, connectedUser, request));
    }

    @Operation(summary = "Update the status of an existing order")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Order status updated successfully", content = @Content),
            @ApiResponse(responseCode = "400", description = "Invalid status type provided", content = @Content),
            @ApiResponse(responseCode = "404", description = "Order not found", content = @Content)
    })
    @PreAuthorize("hasAnyAuthority('UPDATE', 'UPDATE_ORDER')")
    @PatchMapping(value = "/order/{orderId}/status")
    public ResponseEntity<Void> changeStatus(
            @PathVariable UUID orderId, @RequestParam String status,
            Authentication connectedUser) {
        orderService.updateOrderStatus(orderId, status, connectedUser);
        return ResponseEntity.accepted().build();
    }

    //materelized view, refresh with job
    @Operation(summary = "Get order information")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Order responded successfully", content = @Content),
            @ApiResponse(responseCode = "400", description = "Invalid status type provided", content = @Content),
            @ApiResponse(responseCode = "404", description = "Order not found", content = @Content)
    })
    @PreAuthorize("hasAnyAuthority('GET', 'GET_ORDER')")
    @GetMapping(value = "/{orderId}/status")
    public ResponseEntity<OrderResponseDTO> getOrderInfo(@PathVariable UUID orderId, Authentication authentication) {
        return ResponseEntity.ok(orderService.getOrderInfo(orderId, authentication));
    }

}
