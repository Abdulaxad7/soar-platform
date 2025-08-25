package uz.example.client.producer;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.MessagePostProcessor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import uz.example.aop.Logging;
import uz.example.client.event.ProductReportEvent;
import uz.example.entity.InventoryHistory;

@Component
@RequiredArgsConstructor
public class ReportProducer {


    @Value("${spring.rabbitmq.report-exchange}")
    private String reportExchange;

    @Value("${spring.rabbitmq.report-routing}")
    private String reportRouting;

    private final RabbitTemplate rabbitTemplate;

    public void produceReport(InventoryHistory inventoryHistory) {

        ProductReportEvent build = getReport(inventoryHistory);

        System.out.println(build);
        rabbitTemplate.convertAndSend(reportExchange, reportRouting, build, messagePostProcessor());
    }

    private ProductReportEvent getReport(InventoryHistory inventoryHistory) {
        return ProductReportEvent.builder()
                .eventId(inventoryHistory.getId())
                .orderId(inventoryHistory.getOrderId())
                .quantityChange(inventoryHistory.getQuantityChange())
                .productId(inventoryHistory.getProductId())
                .eventType(inventoryHistory.getEventType().name())
                .timestamp(inventoryHistory.getTimestamp())
                .build();
    }

    private MessagePostProcessor messagePostProcessor() {
        return message -> {
            message.getMessageProperties().setHeader("X-TransactionId", Logging.getTransactionId());
            return message;
        };
    }


}
