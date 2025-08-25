package com.example.dto.response_dto;

import com.example.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDTO {

    private UUID orderId;

    private String username;

    private LocalDateTime orderDate;

    private OrderStatus status;

    private String location;

    private Set<OrderItemResponseDTO> orderItem;

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OrderItemResponseDTO {
        private UUID orderItemId;
        private UUID productId;
        private Integer quantity;
    }
}
