package uz.example.consumer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;
import uz.example.aop.Logging;
import uz.example.dto.OrderReportEvent;
import uz.example.service.OrderReportService;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderServiceReportConsumer {

    private final OrderReportService orderReportService;

    @RabbitListener(queues = "report_service_order_queue")
    public void orderReportConsumer(@Header(name = "X-TransactionId") String traceId, OrderReportEvent orderReportEvent){

        log.info("Consuming order-service report...\n{}", orderReportEvent);

        Logging.setTransactionId(traceId);

        orderReportService.orderReport(orderReportEvent);

    }


}
