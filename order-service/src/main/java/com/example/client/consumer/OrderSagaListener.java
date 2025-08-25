package com.example.client.consumer;

import com.example.aop.Logging;
import com.example.client.event.StockInsufficientEvent;
import com.example.client.event.StockReservedEvent;
import com.example.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderSagaListener {

    private final OrderService orderService;

    @RabbitListener(queues = "${spring.rabbitmq.stock-reserved-queue}")
    @Transactional
    public void handleStockReservedEvent(StockReservedEvent event,  @Header("X-TransactionId") String transactionId) {
        Logging.setTransactionId(transactionId);
        log.info("Stock reserved successfully");
        orderService.stockReserved(event);

    }

    @RabbitListener(queues = "${spring.rabbitmq.stock-insufficient-queue}")
    @Transactional
    public void handleStockInsufficientEvent(StockInsufficientEvent event,  @Header("X-TransactionId") String transactionId) {
        Logging.setTransactionId(transactionId);
        log.info("Stock canceled, insufficient product");
        orderService.stockInsufficient(event);
    }
}