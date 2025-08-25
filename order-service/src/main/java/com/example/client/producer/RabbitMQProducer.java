package com.example.client.producer;


import com.example.aop.Logging;
import com.example.client.event.OrderEvent;
import com.example.client.event.ProductEvent;
import com.example.entity.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.MessagePostProcessor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class RabbitMQProducer {

    @Value("${spring.rabbitmq.stock-reserved-routing}")
    private String routing;

    @Value("${spring.rabbitmq.order-exchange}")
    private String orderExchange;

    private final RabbitTemplate template;

    public void convertAndSend(Order order) {
        OrderEvent proxy = getProxy(order);

        template.convertAndSend(orderExchange, routing, proxy, messagePostProcessor());
    }

    private MessagePostProcessor messagePostProcessor() {
        return message -> {
            message.getMessageProperties().setHeader("X-TransactionId", Logging.getTransactionId());
            return message;
        };
    }

    private OrderEvent getProxy(Order order) {
        return OrderEvent.builder()
                .username(order.getUsername())
                .orderId(order.getId())
                .products(order.getOrderItems().stream().map(
                                p -> ProductEvent.builder()
                                        .productId(p.getProductId())
                                        .count(p.getQuantity())
                                        .build()
                        ).collect(Collectors.toSet())
                ).build();
    }
}
