package com.example.service.impl;

import com.example.client.event.StockInsufficientEvent;
import com.example.client.event.StockReservedEvent;
import com.example.client.producer.RabbitMQProducer;
import com.example.dto.request_dto.OrderRequestDTO;
import com.example.dto.response_dto.OrderResponseDTO;
import com.example.entity.Order;
import com.example.entity.OrderItem;
import com.example.enums.OrderStatus;
import com.example.enums.PaymentMethods;
import com.example.enums.Role;
import com.example.handler.exceptions.InvalidStatusTypeException;
import com.example.handler.exceptions.OrderNotFoundException;
import com.example.mapper.OrderMapper;
import com.example.repository.OrderRepository;
import com.example.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final RabbitMQProducer producer;

    private final OrderRepository orderRepository;

    private final OrderMapper orderMapper;

    /*private final ProductVerifier productVerifier;*/

    @Override
    public OrderResponseDTO createAnOrder(OrderRequestDTO orderRequestDTO, Authentication connectedUser, HttpServletRequest request) {
        UserDetails userDetails = (UserDetails) connectedUser.getPrincipal();

        /*if (productVerifier.validateProduct(orderRequestDTO.getItems(), request)) {
            throw new InsufficientProductsException("Insufficient products");
        }*/
        return handleOrderRequest(orderRequestDTO, userDetails);
    }

    @Override
    @Transactional
    public void updateOrderStatus(UUID orderId, String status, Authentication connectedUser) {

        UserDetails userDetails = (UserDetails) connectedUser.getPrincipal();

        Set<String> roles = userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toSet());

        if (!(OrderStatus.DELIVERED.name().equalsIgnoreCase(status) ||
                roles.stream().anyMatch(Role.ADMIN.name()::equals))) {
            throw new InvalidStatusTypeException("Provided order status is not valid");
        }

        Optional<Order> orderById = orderRepository.findOrderByIdAndUsername(orderId, userDetails.getUsername());

        if (orderById.isPresent()) {
            if (!orderById.get().getStatus().equals(OrderStatus.CANCELED)) {
                orderById.get().setStatus(OrderStatus.valueOf(status));
                return;
            }
            throw new InvalidStatusTypeException("The order was canceled before");
        }
        throw new OrderNotFoundException("Order not found");
    }

    @Override
    public OrderResponseDTO getOrderInfo(UUID orderId, Authentication authentication) {
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        Optional<Order> optional = orderRepository.findOrderByIdAndUsername(orderId, userDetails.getUsername());

        if (optional.isPresent()) {
            Order order = optional.get();
            return orderMapper.toOrderResponseDTO(order);
        }
        throw new OrderNotFoundException("Order Not found");
    }

    @Override
    @Transactional
    public void stockReserved(StockReservedEvent event) {
        Optional<Order> orderById = orderRepository.findOrderById(event.getOrderId());

        if (orderById.isPresent()) {
            Order order = orderById.get();
            order.setStatus(OrderStatus.CONFIRMED);
        }
    }

    @Override
    @Transactional
    public void stockInsufficient(StockInsufficientEvent event) {
        Optional<Order> orderById = orderRepository.findOrderById(event.getOrderId());

        if (orderById.isPresent()) {
            Order order = orderById.get();
            order.setStatus(OrderStatus.CANCELED);
        }
    }

    private OrderResponseDTO handleOrderRequest(OrderRequestDTO orderRequestDTO, UserDetails principal) {
        Order order = Order.builder()
                .location(orderRequestDTO.getOrderLocation())
                .username(principal.getUsername())
                .status(OrderStatus.PENDING)
                .paymentMethods(PaymentMethods.valueOf(orderRequestDTO.getPaymentMethod()))
                .orderItems(
                        orderRequestDTO.getItems().stream().map(
                                item -> OrderItem.builder()
                                        .productId(item.getProductId())
                                        .quantity(item.getQuantity())
                                        .build()
                        ).collect(Collectors.toSet())
                ).build();


        Order saved = save(order);

        producer.convertAndSend(saved);

        return orderMapper.toOrderResponseDTO(saved);
    }

    public Order save(Order order) {
        return orderRepository.save(order);
    }
}
