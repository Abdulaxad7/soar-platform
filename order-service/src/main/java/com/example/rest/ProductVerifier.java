package com.example.rest;


import com.example.dto.request_dto.OrderRequestDTO;
import com.example.handler.exceptions.InventoryServiceIsUnavailableException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.NotEmpty;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Set;
import java.util.UUID;


@Slf4j
@Component
@RequiredArgsConstructor
public class ProductVerifier {

    @Value("${spring.rest.inventory-service-product-verifier}")
    private String url;

    private final RestTemplate restTemplate;

//    @CircuitBreaker(name = "validateProduct", fallbackMethod = "fallBackMethod")
    public boolean validateProduct(@NotEmpty(message = "Product items are required") Set<OrderRequestDTO.OrderItemRequestDTO> items, HttpServletRequest httpRequest) {
        List<UUID> list = items.stream().map(OrderRequestDTO.OrderItemRequestDTO::getProductId).toList();

        HttpHeaders httpHeaders = new HttpHeaders();
        String header = httpRequest.getHeader(HttpHeaders.AUTHORIZATION);

        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
        httpHeaders.setBearerAuth(header.substring(7));

        HttpEntity<List<UUID>> http = new HttpEntity<>(list, httpHeaders);

        ResponseEntity<Boolean> booleanResponseEntity = restTemplate.postForEntity(url, http, Boolean.class);

        return Boolean.TRUE.equals(booleanResponseEntity.getBody());

    }

    public boolean fallBackMethod(Set<OrderRequestDTO.OrderItemRequestDTO> items, HttpServletRequest httpRequest, Throwable t) {
        log.error("Fallback method for product validation called. Inventory service is unavailable. Passed values: {}. Cause: {}", items, t.getMessage());
        throw new InventoryServiceIsUnavailableException("The inventory service is currently unavailable. Please try again later.");
    }
}
