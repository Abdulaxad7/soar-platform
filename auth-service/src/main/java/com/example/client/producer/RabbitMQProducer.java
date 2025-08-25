package com.example.client.producer;

import com.example.aop.Logging;
import com.example.client.dto.UserEventDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.MessagePostProcessor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class RabbitMQProducer {

    private final RabbitTemplate rabbitTemplate;
    private final JdbcTemplate jdbcTemplate;
    private final ObjectMapper objectMapper;

    @Value("${spring.rabbitmq.report-routing}")
    public String reportRouting;

    @Value("${spring.rabbitmq.report-exchange}")
    public String reportExchange;

    @Scheduled(fixedDelay = 10000)
    public void produceReport() {
        jdbcTemplate.query(
                "SELECT * FROM fetch_and_mark_outbox_events(?)",
                ps -> ps.setInt(1, 50),
                rs -> {
                    UUID eventId = UUID.fromString(rs.getString("id"));
                    String payload = rs.getString("payload");
                    String eventType = rs.getString("event_type");
                    try {

                        UserEventDTO
                                userEventDTO = objectMapper.readValue(payload, UserEventDTO.class);

                        userEventDTO.setEventType(eventType);

                        rabbitTemplate.convertAndSend(reportExchange, reportRouting, userEventDTO, messagePostProcessor());
                    } catch (JsonProcessingException e) {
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
