package uz.example.consumer;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;
import uz.example.aop.Logging;
import uz.example.dto.ProductReportEvent;
import uz.example.service.ProductReportService;

@Slf4j
@Component
@RequiredArgsConstructor
public class ProductServiceReportConsumer {

    private final ProductReportService productReportService;

    @RabbitListener(queues = "report_service_inventory_queue")
    public void productReportConsumer(@Header(name = "X-TransactionId") String traceId, ProductReportEvent productReportEvent){
        log.info("Consuming product report... \n{}", productReportEvent);
        Logging.setTransactionId(traceId);
        productReportService.reportProduct(productReportEvent);
    }

}
