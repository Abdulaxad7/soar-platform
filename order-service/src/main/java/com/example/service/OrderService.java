package com.example.service;


import com.example.client.event.StockInsufficientEvent;
import com.example.client.event.StockReservedEvent;
import com.example.dto.request_dto.OrderRequestDTO;
import com.example.dto.response_dto.OrderResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpRequest;
import org.springframework.security.core.Authentication;

import java.util.UUID;

public interface OrderService {
    OrderResponseDTO createAnOrder(@Valid OrderRequestDTO orderRequestDTO, Authentication authentication, HttpServletRequest request);

    void updateOrderStatus(UUID orderId, String status, Authentication connectedUser);

    void stockReserved(StockReservedEvent event);

    void stockInsufficient(StockInsufficientEvent event);

    OrderResponseDTO getOrderInfo(UUID orderId, Authentication authentication);
}
