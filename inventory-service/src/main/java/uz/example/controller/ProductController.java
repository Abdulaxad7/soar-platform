package uz.example.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import uz.example.dto.request_dto.ProductRequestDTO;
import uz.example.dto.response_dto.ProductResponseDTO;
import uz.example.enums.EventType;
import uz.example.service.ProductService;

import java.util.List;
import java.util.UUID;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
@PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
@Tag(name = "Product", description = "Endpoints for managing products by customers and admins")
public class ProductController {

    private final ProductService productService;

    @Operation(summary = "Get a single product by its ID", description = "Retrieves a product owned by the authenticated user.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved the product.",
                    content = @Content(schema = @Schema(implementation = ProductResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Product not found or not owned by the user."),
            @ApiResponse(responseCode = "401", description = "Unauthorized, authentication is required.")
    })
    @PreAuthorize("hasAuthority('GET')")
    @GetMapping("/")
    public ResponseEntity<ProductResponseDTO> getProduct(
            @Parameter(description = "The unique ID of the product", required = true) @RequestParam UUID productId,
            Authentication authentication
    ) {
        return ResponseEntity.ok(productService.getProduct(productId, authentication));
    }

    @Operation(summary = "Get all products for the authenticated user", description = "Retrieves a list of all products associated with the authenticated user's account.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved the list of products.",
                    content = @Content(schema = @Schema(implementation = ProductResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "Unauthorized, authentication is required.")
    })
    @PreAuthorize("hasAuthority('GET')")
    @GetMapping("/all")
    public ResponseEntity<List<ProductResponseDTO>> getProducts(Authentication connectedUser) {
        return ResponseEntity.ok(productService.getAllProducts(connectedUser));
    }


    @Operation(summary = "Create a new product", description = "Creates a new product and associates it with the authenticated user.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Product successfully created.",
                    content = @Content(schema = @Schema(implementation = ProductResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid product data provided."),
            @ApiResponse(responseCode = "401", description = "Unauthorized, authentication is required.")
    })
    @PreAuthorize("hasAuthority('CREATE')")
    @PostMapping(value = {"/"})
    public ResponseEntity<ProductResponseDTO> saveProduct(
            @Parameter(description = "DTO with product details", required = true) @RequestBody @Valid ProductRequestDTO productRequestDTO,
            Authentication connectedUser
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productService.saveProduct(productRequestDTO, connectedUser));
    }


    @Operation(summary = "Remove a product from stock", description = "Completely removes a product from the inventory. The product must be owned by the authenticated user.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Product successfully removed."),
            @ApiResponse(responseCode = "404", description = "Product not found or not owned by the user."),
            @ApiResponse(responseCode = "401", description = "Unauthorized, authentication is required.")
    })
    @PreAuthorize("hasAuthority('DELETE')")
    @DeleteMapping(value = {"/"})
    public ResponseEntity<Void> removeProduct(
            @Parameter(description = "The unique ID of the product to remove", required = true) @RequestParam UUID productId,
            Authentication connectedUser
    ) {
        productService.removeProductFromStock(productId, connectedUser);
        return ResponseEntity.noContent().build();
    }


    @Operation(summary = "Update product stock quantity", description = "Updates the quantity of a product in stock.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "Product stock successfully updated.",
                    content = @Content(schema = @Schema(implementation = ProductResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request parameters (e.g., change value or eventType)."),
            @ApiResponse(responseCode = "404", description = "Product not found or not owned by the user."),
            @ApiResponse(responseCode = "401", description = "Unauthorized, authentication is required.")
    })
    @PreAuthorize("hasAuthority('UPDATE')")
    @PatchMapping(value = "/update")
    public ResponseEntity<ProductResponseDTO> updateProductStock(
            @Parameter(description = "The unique ID of the product to update", required = true) @RequestParam UUID productId,
            @Parameter(description = "The quantity to change", required = true) @RequestParam @Min(1) @Max(500) Integer change,
            @Parameter(description = "The type of stock change (ADDED or REMOVED)", required = true) @RequestParam EventType eventType,
            Authentication connectedUser
    ) {
        if (eventType != EventType.ADDED && eventType != EventType.REMOVED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid eventType. Allowed values are ADDED and REMOVED.");
        }
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(productService.updateInStock(productId, change, eventType, connectedUser));
    }

    @Operation(summary = "Validate products whether they exists by id")
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/validate")
    public ResponseEntity<Boolean> validateProducts(
            @Parameter(description = "DTO with product ids", required = true) @RequestBody List<UUID> ids) {
        return ResponseEntity.status(200).body(productService.validateProducts(ids));
    }
}
