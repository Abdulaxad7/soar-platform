package com.example.client.producer;

import com.example.aop.Logging;
import com.example.client.event.OrderReportEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.MessagePostProcessor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ReportProducer {

    private final RabbitTemplate rabbitTemplate;

    private final JdbcTemplate jdbcTemplate;

    private final ObjectMapper objectMapper;

    @Value("${spring.rabbitmq.report-routing}")
    private String reportRouting;

    @Value("${spring.rabbitmq.report-exchange}")
    private String reportExchange;

    @Scheduled(fixedDelay = 10000)
    public void produceReport() {
        jdbcTemplate.query(
                "SELECT * FROM fetch_and_mark_outbox_events(?)",
                ps -> ps.setInt(1, 50),
                rs -> {
                    try {

                        String payload = rs.getString("payload");
                        System.out.println(payload);
                        OrderReportEvent orderReportEvent = objectMapper.readValue(payload, OrderReportEvent.class);
                        System.out.println(orderReportEvent);
                        rabbitTemplate.convertAndSend(reportExchange, reportRouting, orderReportEvent, messagePostProcessor());

                        }catch (JsonProcessingException e){
                        throw new RuntimeException(e);
                    }
                    }
        );

    }

    private MessagePostProcessor messagePostProcessor() {
        return message -> {
            message.getMessageProperties().setHeader("X-TransactionId", Logging.getTransactionId());
            return message;
        };
    }
}
