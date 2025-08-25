package uz.example.client.consumer;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import uz.example.aop.Logging;
import uz.example.client.event.OrderEvent;
import uz.example.service.ProductService;

@Slf4j
@Component
@RequiredArgsConstructor
public class InventorySagaListener {

    private final ProductService productService;

    @RabbitListener(queues = "${spring.rabbitmq.order-created-queue}")
    @Transactional
    public void handleOrderCreatedEvent(OrderEvent event, @Header("X-TransactionId") String transactionId) {
        log.info("Handling request to reserve stock...: Order event: {}", event);
        Logging.setTransactionId(transactionId);
        productService.reserveStock(event);
    }

}
