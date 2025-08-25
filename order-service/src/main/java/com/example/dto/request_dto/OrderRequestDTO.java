package com.example.dto.request_dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.Set;
import java.util.UUID;


@Setter
@Getter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestDTO {

    @NotBlank(message = "Payment method is required")
    @Pattern(regexp = "CREDIT_CARD|PAYPAL|BANK_TRANSFER", message = "Payment method must be one of: CREDIT_CARD, PAYPAL, BANK_TRANSFER")
    private String paymentMethod;

    @NotBlank(message = "Location are required")
    private String orderLocation;

    @Null
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String status;

    @NotEmpty(message = "Product items are required")
    private Set<OrderItemRequestDTO> items;

    @Setter
    @Getter
    @Builder
    @ToString
    @AllArgsConstructor
    @NoArgsConstructor
    public static class OrderItemRequestDTO {
        @NotNull(message = "Product id cannot be blank")
        private UUID productId;

        @NotNull(message = "Quantity cannot be null")
        @Min(value = 1, message = "Quantity must be at least 1")
        @Max(value = 100, message = "Quantity cannot exceed 100")
        private Integer quantity;

    }
}
