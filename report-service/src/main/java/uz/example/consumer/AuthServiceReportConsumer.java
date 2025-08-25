package uz.example.consumer;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import uz.example.aop.Logging;
import uz.example.dto.UserEventDTO;
import uz.example.service.AuthReportService;


@Slf4j
@Component
@RequiredArgsConstructor
public class AuthServiceReportConsumer {

    private final AuthReportService authReportService;
    @RabbitListener(queues = "auth_service_report_queue")
    @Transactional
    public void authReportConsumer(@Header("X-TransactionId") String transactionId, UserEventDTO userEventDTO){

        Logging.setTransactionId(transactionId);
        authReportService.authReport(userEventDTO);
    }
}
