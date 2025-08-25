package com.example.configuration;


import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfiguration {

    @Value("${spring.rabbitmq.stock-reserved-queue}")
    private String stockReservedQueue;

    @Value("${spring.rabbitmq.stock-insufficient-queue}")
    private String stockInsufficientQueue;

    @Value("${spring.rabbitmq.order-exchange}")
    private String orderExchange;

    @Value("${spring.rabbitmq.inventory-exchange}")
    private String inventoryExchange;

    @Value("${spring.rabbitmq.stock-reserved-routing}")
    private String reservedRouting;

    @Value("${spring.rabbitmq.stock-insufficient-routing}")
    private String insufficientRouting;

    @Value("${spring.rabbitmq.report-queue}")
    private String reportQueue;

    @Value("${spring.rabbitmq.report-exchange}")
    private String reportExchange;

    @Value("${spring.rabbitmq.report-routing}")
    private String reportRouting;


    // exchange where order service will publish
    @Bean
    public TopicExchange orderExchange() {
        return new TopicExchange(orderExchange);
    }

    // exchange where inventory service will publish and order service will consume
    @Bean
    public TopicExchange inventoryExchange() {
        return new TopicExchange(inventoryExchange);
    }

    @Bean
    public TopicExchange reportExchange() {
        return new TopicExchange(reportExchange);
    }

    // queue for successful reservations
    @Bean
    public Queue stockReservedQueue() {
        return new Queue(stockReservedQueue, true);
    }

    // queue for insufficient reservations
    @Bean
    public Queue stockInsufficientQueue() {
        return new Queue(stockInsufficientQueue, true);
    }

    @Bean
    public Queue reportQueue() {
        return new Queue(reportQueue, false);
    }

    // binding stock reserved queue with inventory exchange with routing key
    @Bean
    public Binding bindingStockReserved() {
        return BindingBuilder.bind(stockReservedQueue()).to(inventoryExchange()).with(reservedRouting);
    }

    // binding stock insufficient queue with inventory exchange with routing key
    @Bean
    public Binding bindingStockInsufficient() {
        return BindingBuilder.bind(stockInsufficientQueue()).to(inventoryExchange()).with(insufficientRouting);
    }

    @Bean
    public Binding bindingReport() {
        return BindingBuilder.bind(reportQueue()).to(reportExchange()).with(reportRouting);
    }

    @Bean
    public Jackson2JsonMessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

}
