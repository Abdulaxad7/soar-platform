package uz.example.client.producer;


import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.MessagePostProcessor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import uz.example.aop.Logging;
import uz.example.client.event.OrderEvent;
import uz.example.client.event.StockInsufficientEvent;
import uz.example.client.event.StockReservedEvent;
import uz.example.enums.OrderStatus;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class InventorySagaProducer {

    private final RabbitTemplate rabbitTemplate;


    @Value("${spring.rabbitmq.inventory-exchange}")
    public String inventoryExchange;

    @Value("${spring.rabbitmq.order-created-routing}")
    private String orderRouting;

    @Value("${spring.rabbitmq.stock-insufficient-routing}")
    private String insufficientRouting;

    public void insufficientProducts(OrderEvent event, UUID... productId) {
        StockInsufficientEvent build = StockInsufficientEvent.builder()
                .orderId(event.getOrderId())
                .status(OrderStatus.CANCELED.name())
                .productId(productId)
                .build();

        rabbitTemplate.convertAndSend(inventoryExchange, insufficientRouting, build, messagePostProcessor());

    }
    public void requestConfirmed(OrderEvent event, UUID... productIds) {
        StockReservedEvent build = StockReservedEvent.builder()
                .orderId(event.getOrderId())
                .status(OrderStatus.CONFIRMED.name())
                .productId(productIds)
                .build();

        rabbitTemplate.convertAndSend(inventoryExchange, orderRouting, build, messagePostProcessor());
    }

    private MessagePostProcessor messagePostProcessor(){
        return message -> {
            message.getMessageProperties().setHeader("X-TransactionId", Logging.getTransactionId());
            return message;
        };
    }

}
